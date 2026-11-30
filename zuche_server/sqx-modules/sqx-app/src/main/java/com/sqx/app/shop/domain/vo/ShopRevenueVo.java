package com.sqx.app.shop.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class ShopRevenueVo {
    /**
     * 总收益
     */
    @Schema(description = "总收益")
    private BigDecimal totalRevenue;

    /**
     * 今日收益
     */
    @Schema(description = "今日收益")
    private BigDecimal todayRevenue;

    /**
     * 本月收益
     */
    @Schema(description = "本月收益")
    private BigDecimal monthRevenue;

    /**
     * 本月提现
     */
    @Schema(description = "本月提现")
    private BigDecimal monthWithdraw;
}
