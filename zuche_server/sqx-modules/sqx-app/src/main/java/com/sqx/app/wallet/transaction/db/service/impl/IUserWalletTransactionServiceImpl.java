package com.sqx.app.wallet.transaction.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.db.service.IUserWalletTransactionService;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户钱包交易记录表 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-13 15:12:03
 */
@Service
public class IUserWalletTransactionServiceImpl extends ServiceImpl<UserWalletTransactionMapper, UserWalletTransaction> implements IUserWalletTransactionService {

    @Override
    public BigDecimal sumRecharge(Long userId) {
        return this.baseMapper.sumRecharge(userId);
    }

    @Override
    public BigDecimal sumAmount(Long userId, LocalDateTime startTime, LocalDateTime endTime) {
        return this.baseMapper.sumAmount(userId, startTime, endTime);
    }

    @Override
    public BigDecimal sumAmount(Long userId) {
        return this.baseMapper.sumAmountByUserId(userId);
    }

    @Override
    public void saveRefund(Long userId, BigDecimal amount) {
        UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
        userWalletTransaction.setUserId(userId);
        userWalletTransaction.setTransactionType(3);
        userWalletTransaction.setDirection(1);
        userWalletTransaction.setStatus(2);
        userWalletTransaction.setTitle("退款到账");
        userWalletTransaction.setDescription("退款到账: " + amount.toPlainString());
        userWalletTransaction.setType(1);
        userWalletTransaction.setAmount(amount);

        this.save(userWalletTransaction);
    }
}
