package com.sqx.app.sysEvaluate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.utils.BaiDuUtils;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.sysEvaluate.db.mapper.SysEvaluateMapper;
import com.sqx.app.sysEvaluate.domain.entity.SysEvaluate;
import com.sqx.app.sysEvaluate.service.SysEvaluateService;
import com.sqx.common.core.domain.Result;
import com.sqx.system.db.mapper.SysConfigDao;
import com.sqx.system.service.SysConfigService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/3/27 17:18
 */
@Service
public class SysEvaluateServiceImpl extends ServiceImpl<SysEvaluateMapper, SysEvaluate> implements SysEvaluateService {

    @Resource
    private CarShopMapper carShopMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private CarOrderMapper carOrderMapper;


    @Override
    public Result getEvaluateList(Integer page, Integer limit, SysEvaluate sysEvaluate) {
        Page<SysEvaluate> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        // 查看所有的商家评价
        IPage<SysEvaluate> evaluateIPage = baseMapper.selectPageByEvaluateList(pages, sysEvaluate);
        return Result.success(evaluateIPage);

    }

    @Override
    public Result getEvaluateList1(Integer page, Integer limit, Long shopId) {
        Page<SysEvaluate> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>(1, Integer.MAX_VALUE);
        }
        // 查看所有的商家评价
        IPage<SysEvaluate> evaluateIPage = baseMapper.selectPageByEvaluateList1(pages, shopId);
        return Result.success(evaluateIPage);

    }

    @Override
    public Result updateEvaluateState(SysEvaluate sysEvaluate) {
        SysEvaluate evaluate = baseMapper.selectById(sysEvaluate.getEvaluateId());
        if (evaluate != null) {
            if (StringUtils.isNotBlank(sysEvaluate.getFeedbackContent())) {
                evaluate.setFeedbackContent(sysEvaluate.getFeedbackContent());
            }
            evaluate.setFeedbackStatus(sysEvaluate.getFeedbackStatus());
            int result = baseMapper.updateById(evaluate);
            if (result > 0) {
                if (evaluate.getFeedbackStatus() == 1) {
                    carShopMapper.updateShopEvaluateStar(evaluate.getShopId());
                    CarOrder carOrder = carOrderMapper.selectOne(new LambdaQueryWrapper<CarOrder>().eq(CarOrder::getId, evaluate.getOrderId()));
                    if (carOrder != null) {
                        carOrder.setIsComment(1);
                        carOrderMapper.updateById(carOrder);
                        return Result.success();
                    }
                } else {
                    return Result.success();
                }
            } else {
                return Result.failed("评价审核失败");
            }
        }
        return Result.failed("未找到该条评价，请检查");
    }

    @Override
    public Result appEvaluate(Long userId, Long shopId, String evaluateMessage, Integer satisfactionFlag, String evaluateImg, Long orderId) {
        UserEntity user = userMapper.selectById(userId);
        if (user == null) {
            return Result.failed("用户信息不存在,请重新登录");
        }
        CarShop carShop = carShopMapper.selectById(shopId);
        if (carShop == null) {
            return Result.failed("商家信息不存在");
        }
        if (carShop.getUserId().equals(userId)) {
            return Result.failed("您不能评价自己发布的店铺！");
        }
        String value = sysConfigDao.queryByKey("baidu_examine").getParamValue();
        if ("1".equals(value)) {
            if (StringUtils.isNotBlank(evaluateMessage)) {
                if (BaiDuUtils.auditBaiDuText(evaluateMessage)) {
                    return Result.failed("您发布的内容包含敏感词汇");
                }
            }
            if (StringUtils.isNotBlank(evaluateImg)) {
                if (BaiDuUtils.auditBaiDuImg(evaluateImg)) {
                    return Result.failed("您发布的图片不合规");
                }
            }
        }
        SysEvaluate sysEvaluate = new SysEvaluate();
        sysEvaluate.setShopId(carShop.getId());
        sysEvaluate.setUserId(user.getUserId());
        sysEvaluate.setOrderId(orderId);
        if (StringUtils.isNotBlank(evaluateMessage)) {
            sysEvaluate.setEvaluateMessage(evaluateMessage);
        }
        sysEvaluate.setSatisfactionFlag(satisfactionFlag);
        if (StringUtils.isNotBlank(evaluateImg)) {
            sysEvaluate.setEvaluateImg(evaluateImg);
        }
        sysEvaluate.setFeedbackStatus(0);
        sysEvaluate.setCreateTime(new Date());
        baseMapper.insert(sysEvaluate);
        return Result.success();
    }

}
