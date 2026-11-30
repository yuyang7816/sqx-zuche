package com.sqx.app.wallet.wallet.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/1/16
 */
@Data
public class UserWalletUpdateAmountBo {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "操作 INCR=增加 DECR=减少")
    private String operator;

    @Schema(description = "金额")
    private BigDecimal amount;
}
