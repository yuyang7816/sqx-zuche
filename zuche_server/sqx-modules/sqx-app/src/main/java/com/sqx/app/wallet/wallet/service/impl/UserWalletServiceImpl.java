package com.sqx.app.wallet.wallet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.referral.withdraw.db.service.IWithdrawRecordService;
import com.sqx.app.referral.withdraw.domain.entity.WithdrawRecord;
import com.sqx.app.wallet.transaction.db.service.IUserWalletTransactionService;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.app.wallet.wallet.db.service.IUserWalletService;
import com.sqx.app.wallet.wallet.domain.bo.*;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.app.wallet.wallet.domain.vo.UserWalletVo;
import com.sqx.app.wallet.wallet.enums.Operator;
import com.sqx.app.wallet.wallet.service.UserWalletService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.redis.utils.ConfigUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 用户钱包主表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-13 15:09:58
 */
@Slf4j
@Service
public class UserWalletServiceImpl implements UserWalletService {

    @Resource
    private IUserWalletService iUserWalletService;
    @Resource
    private IUserWalletTransactionService iUserWalletTransactionService;
    @Resource
    private IWithdrawRecordService iWithdrawRecordService;

    @Override
    public void saveInfo(UserWalletSaveBo userWalletSaveBo) {
        UserWallet userWallet = new UserWallet();
        BeanUtils.copyProperties(userWalletSaveBo, userWallet);

        iUserWalletService.save(userWallet);
    }

    @Override
    public IPage<UserWalletVo> pageInfo(UserWalletPageBo userWalletPageBo) {
        Page<UserWallet> initPage = PageUtil.initPage(userWalletPageBo.getPage(), userWalletPageBo.getLimit());

        QueryWrapper<UserWallet> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(UserWallet::getCreateTime);

        IPage<UserWallet> iPage = iUserWalletService.page(initPage, queryWrapper);
        List<UserWalletVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (UserWallet record : iPage.getRecords()) {
                UserWalletVo vo = new UserWalletVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<UserWalletVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public UserWalletVo info(UserWalletInfoBo userWalletInfoBo) {
        UserWallet userWallet = iUserWalletService.getById(userWalletInfoBo.getId());
        if (Objects.isNull(userWallet)) {
            throw new BizException("信息不存在");
        }

        UserWalletVo vo = new UserWalletVo();
        BeanUtils.copyProperties(userWallet, vo);
        return vo;
    }

    @Override
    public void updateInfo(UserWalletUpdateBo userWalletUpdateBo) {
        UserWallet userWallet = new UserWallet();
        BeanUtils.copyProperties(userWalletUpdateBo, userWallet);

        iUserWalletService.updateById(userWallet);
    }

    @Override
    public void delete(UserWalletInfoBo userWalletInfoBo) {
        iUserWalletService.removeById(userWalletInfoBo.getId());
    }

    @Override
    public UserWalletVo my() {
        UserWallet userWallet = iUserWalletService.getByUserId(UserContextHolder.getAppUserId());
        if (Objects.isNull(userWallet)) {
            throw new BizException("钱包不存在");
        }

        UserWalletVo vo = new UserWalletVo();
        BeanUtils.copyProperties(userWallet, vo);

        BigDecimal rechargeAmount = iUserWalletTransactionService.sumRecharge(userWallet.getUserId());
        vo.setRechargeAmount(rechargeAmount);
        return vo;
    }

    @Override
    public void withdraw(WalletWithdrawBo walletWithdrawBo) {
        UserWallet userWallet = iUserWalletService.getByUserId(walletWithdrawBo.getUserId());
        if (Objects.isNull(userWallet)) {
            throw new BizException("钱包不存在");
        }

        if (walletWithdrawBo.getAmount().compareTo(userWallet.getAmount()) > 0) {
            throw new BizException("余额不足");
        }

        String maxAmount = ConfigUtil.getConfigValue("sys_withdraw_max");
        if (walletWithdrawBo.getAmount().compareTo(new BigDecimal(maxAmount)) > 0) {
            throw new BizException("最大提现金额为" + maxAmount);
        }

        String minAmount = ConfigUtil.getConfigValue("sys_withdraw_min");
        if (walletWithdrawBo.getAmount().compareTo(new BigDecimal(minAmount)) < 0) {
            throw new BizException("最小提现金额为" + maxAmount);
        }

        // 计算到账金额
        String serviceFeeRate = ConfigUtil.getConfigValue("sys_withdraw_rate");
        BigDecimal serviceFee = walletWithdrawBo.getAmount().multiply(new BigDecimal(serviceFeeRate));
        BigDecimal actualAmount = walletWithdrawBo.getAmount().subtract(serviceFee);

        // 保存提现记录
        WithdrawRecord withdrawRecord = new WithdrawRecord();
        withdrawRecord.setUserId(walletWithdrawBo.getUserId());
        withdrawRecord.setAmount(walletWithdrawBo.getAmount());
        withdrawRecord.setActualAmount(actualAmount);
        withdrawRecord.setServiceFee(serviceFee);
        withdrawRecord.setAccountType(walletWithdrawBo.getAccountType());
        withdrawRecord.setType(2);
        withdrawRecord.setStatus(1);

        iWithdrawRecordService.save(withdrawRecord);

        // 扣除商户钱包
        iUserWalletService.decr(walletWithdrawBo.getUserId(), walletWithdrawBo.getAmount());
    }

    @Override
    public void updateAmount(UserWalletUpdateAmountBo userWalletUpdateAmountBo) {
        if (Operator.INCR.name().equals(userWalletUpdateAmountBo.getOperator())) {
            UserWallet userWallet = iUserWalletService.getByUserId(userWalletUpdateAmountBo.getUserId());
            if (Objects.isNull(userWallet)) {
                userWallet = new UserWallet();
                userWallet.setUserId(userWalletUpdateAmountBo.getUserId());
                userWallet.setAmount(BigDecimal.ZERO);
                userWallet.setShopAmount(BigDecimal.ZERO);
                userWallet.setCreateTime(LocalDateTime.now());
                iUserWalletService.save(userWallet);
            }
            iUserWalletService.incr(userWalletUpdateAmountBo.getUserId(), userWalletUpdateAmountBo.getAmount());
            UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
            userWalletTransaction.setUserId(userWalletUpdateAmountBo.getUserId());
            userWalletTransaction.setAmount(userWalletUpdateAmountBo.getAmount());
            userWalletTransaction.setTransactionType(5);
            userWalletTransaction.setDirection(1);
            userWalletTransaction.setBizType(12);
            userWalletTransaction.setStatus(2);
            userWalletTransaction.setTitle("系统充值");
            userWalletTransaction.setDescription("系统充值金额：" + userWalletUpdateAmountBo.getAmount());
            userWalletTransaction.setType(1);
            userWalletTransaction.setCreateTime(LocalDateTime.now());
            iUserWalletTransactionService.save(userWalletTransaction);
            return;
        }

        if (Operator.DECR.name().equals(userWalletUpdateAmountBo.getOperator())) {
            UserWallet userWallet = iUserWalletService.getByUserId(userWalletUpdateAmountBo.getUserId());
            if (Objects.isNull(userWallet)) {
                userWallet = new UserWallet();
                userWallet.setUserId(userWalletUpdateAmountBo.getUserId());
                userWallet.setAmount(BigDecimal.ZERO);
                userWallet.setShopAmount(BigDecimal.ZERO);
                userWallet.setCreateTime(LocalDateTime.now());
                iUserWalletService.save(userWallet);
            }
            if (userWallet.getAmount().compareTo(userWalletUpdateAmountBo.getAmount()) < 0) {
                userWallet.setAmount(BigDecimal.ZERO);
                iUserWalletService.updateById(userWallet);
            } else {
                iUserWalletService.decr(userWalletUpdateAmountBo.getUserId(), userWalletUpdateAmountBo.getAmount());
            }
            UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
            userWalletTransaction.setUserId(userWalletUpdateAmountBo.getUserId());
            userWalletTransaction.setAmount(userWalletUpdateAmountBo.getAmount());
            userWalletTransaction.setTransactionType(5);
            userWalletTransaction.setDirection(2);
            userWalletTransaction.setBizType(12);
            userWalletTransaction.setStatus(2);
            userWalletTransaction.setTitle("系统减少金额");
            userWalletTransaction.setDescription("系统减少金额：" + userWalletUpdateAmountBo.getAmount());
            userWalletTransaction.setType(1);
            userWalletTransaction.setCreateTime(LocalDateTime.now());
            iUserWalletTransactionService.save(userWalletTransaction);
            return;
        }

        log.error("不支持的操作: [{}]", userWalletUpdateAmountBo.getOperator());
        throw new BizException("不支持的操作");
    }
}
