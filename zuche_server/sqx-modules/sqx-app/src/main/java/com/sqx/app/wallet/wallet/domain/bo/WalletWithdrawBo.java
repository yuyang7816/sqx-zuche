package com.sqx.app.wallet.wallet.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/1/14
 */
@Data
public class WalletWithdrawBo {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "提现账户 1微信 2支付宝")
    private Integer accountType;
}
