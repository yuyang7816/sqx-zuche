package com.sqx.app.wallet.transaction.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户钱包交易记录表 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-13 15:12:03
 */
public interface UserWalletTransactionMapper extends BaseMapper<UserWalletTransaction> {

    BigDecimal sumRecharge(@Param("userId") Long userId);

    BigDecimal sumAmount(@Param("userId") Long userId, @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime);

    BigDecimal sumAmountByUserId(@Param("userId") Long userId);
}
