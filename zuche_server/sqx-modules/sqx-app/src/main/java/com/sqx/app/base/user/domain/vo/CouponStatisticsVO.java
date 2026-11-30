package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/3/17
 */
@Data
public class CouponStatisticsVO {

    /**
     * 已领取优惠券数
     */
    @Schema(description = "已领取优惠券数")
    private Long totalCount;

    /**
     * 已使用优惠券数
     */
    @Schema(description = "已使用优惠券数")
    private Long usedCount;

    /**
     * 失效优惠券数
     */
    @Schema(description = "失效优惠券数")
    private Long expireCount;

    /**
     * 已领取优惠券金额
     */
    @Schema(description = "已领取优惠券金额")
    private BigDecimal totalAmount;

    /**
     * 已使用优惠券金额
     */
    @Schema(description = "已使用优惠券金额")
    private BigDecimal usedAmount;

    /**
     * 失效优惠券金额
     */
    @Schema(description = "失效优惠券金额")
    private BigDecimal expireAmount;
}
