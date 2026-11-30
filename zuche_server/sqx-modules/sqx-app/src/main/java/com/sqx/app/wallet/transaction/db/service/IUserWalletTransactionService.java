package com.sqx.app.wallet.transaction.db.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户钱包交易记录表 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-13 15:12:03
 */
public interface IUserWalletTransactionService extends IService<UserWalletTransaction> {

    BigDecimal sumRecharge(Long userId);

    BigDecimal sumAmount(Long userId, LocalDateTime startTime, LocalDateTime endTime);

    BigDecimal sumAmount(Long userId);

    void saveRefund(Long userId, BigDecimal amount);
}
