package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/12/29
 */
@Data
public class WithdrawStatisticsVo {

    @Schema(description = "总金额")
    private BigDecimal totalAmount;

    @Schema(description = "总次数")
    private Long totalCount;

    @Schema(description = "待转帐次数")
    private Long waitCount;
}
