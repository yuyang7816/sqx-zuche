package com.sqx.app.vip.plan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.vip.plan.db.service.IVipPlanService;
import com.sqx.app.vip.plan.domain.bo.VipPlanInfoBo;
import com.sqx.app.vip.plan.domain.bo.VipPlanPageBo;
import com.sqx.app.vip.plan.domain.bo.VipPlanSaveBo;
import com.sqx.app.vip.plan.domain.bo.VipPlanUpdateBo;
import com.sqx.app.vip.plan.domain.entity.VipPlan;
import com.sqx.app.vip.plan.domain.vo.VipPlanVo;
import com.sqx.app.vip.plan.service.VipPlanService;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 会员套餐	 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 16:51:13
 */
@Service
public class VipPlanServiceImpl implements VipPlanService {

    @Resource
    private IVipPlanService iVipPlanService;

    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserWalletTransactionMapper userWalletTransactionMapper;

    @Resource
    private MessagesMapper messagesMapper;

    @Override
    public void saveInfo(VipPlanSaveBo vipPlanSaveBo) {
        VipPlan vipPlan = new VipPlan();
        BeanUtils.copyProperties(vipPlanSaveBo, vipPlan);

        iVipPlanService.save(vipPlan);
    }

    @Override
    public IPage<VipPlanVo> pageInfo(VipPlanPageBo vipPlanPageBo) {
        Page<VipPlan> initPage = PageUtil.initPage(vipPlanPageBo.getPage(), vipPlanPageBo.getLimit());

        QueryWrapper<VipPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(VipPlan::getCreateTime);

        IPage<VipPlan> iPage = iVipPlanService.page(initPage, queryWrapper);
        List<VipPlanVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (VipPlan record : iPage.getRecords()) {
                VipPlanVo vo = new VipPlanVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<VipPlanVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public VipPlanVo info(VipPlanInfoBo vipPlanInfoBo) {
        VipPlan vipPlan = iVipPlanService.getById(vipPlanInfoBo.getId());
        if (Objects.isNull(vipPlan)) {
            throw new BizException("信息不存在");
        }

        VipPlanVo vo = new VipPlanVo();
        BeanUtils.copyProperties(vipPlan, vo);
        return vo;
    }

    @Override
    public void updateInfo(VipPlanUpdateBo vipPlanUpdateBo) {
        VipPlan vipPlan = new VipPlan();
        BeanUtils.copyProperties(vipPlanUpdateBo, vipPlan);

        iVipPlanService.updateById(vipPlan);
    }

    @Override
    public void delete(VipPlanInfoBo vipPlanInfoBo) {
        iVipPlanService.removeById(vipPlanInfoBo.getId());
    }

    @Override
    public List<VipPlanVo> list() {
        List<VipPlan> vipPlanList = iVipPlanService.list();

        List<VipPlanVo> voList = CollectionUtils.isNotEmpty(vipPlanList) ? vipPlanList.stream().map(vipPlan -> {
            VipPlanVo vo = new VipPlanVo();
            BeanUtils.copyProperties(vipPlan, vo);
            return vo;
        }).collect(Collectors.toList()) : Collections.emptyList();

        return voList;
    }

    @Override
    public void payVipOrder(String orderNo) {
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(orderNo);
        if (payDetails != null) {
            VipPlan vipPlan = iVipPlanService.getById(payDetails.getRelationId());
            if (vipPlan != null) {
                UserEntity user = userMapper.selectById(payDetails.getUserId());
                if (user != null && user.getIsVip() == 0) {
                    user.setIsVip(1);
                    user.setVipEndTime(LocalDateTime.now().plusMonths(vipPlan.getMonth()));
                    userMapper.updateById(user);
                } else if (user != null && user.getIsVip() == 1) {
                    user.setVipEndTime(user.getVipEndTime().plusMonths(vipPlan.getMonth()));
                    userMapper.updateById(user);
                }
                UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                userWalletTransaction.setUserId(payDetails.getUserId());
                userWalletTransaction.setTransactionType(2);
                userWalletTransaction.setStatus(2);
                userWalletTransaction.setDirection(2);
                userWalletTransaction.setAmount(payDetails.getAmount());
                userWalletTransaction.setTitle("开通会员");
                userWalletTransaction.setDescription("开通会员: " + payDetails.getAmount());
                userWalletTransaction.setType(1);
                userWalletTransaction.setBizType(1);
                userWalletTransaction.setBizId(payDetails.getId());
                userWalletTransaction.setCreateTime(LocalDateTime.now());
                userWalletTransactionMapper.insert(userWalletTransaction);
                Messages messageInfo = new Messages();
                messageInfo.setUserId(payDetails.getUserId());
                if (user != null) {
                    messageInfo.setUserName(user.getUserName());
                }
                messageInfo.setTitle("开通会员");
                messageInfo.setContent("您已成功开通会员");
                messageInfo.setType(2);
                messageInfo.setIsRead(0);
                messageInfo.setCreateTime(LocalDateTime.now());
                messageInfo.setDataId(vipPlan.getId());
                messagesMapper.insert(messageInfo);
            }
        }
    }
}
