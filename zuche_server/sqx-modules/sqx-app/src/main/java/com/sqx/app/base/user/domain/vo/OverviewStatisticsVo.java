package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 经营数据总览
 */
@Data
public class OverviewStatisticsVo {

    @Schema(description = "总用户数")
    private Long userCount;

    @Schema(description = "今日新增用户数")
    private Long todayUserCount;

    @Schema(description = "本月新增用户数")
    private Long monthUserCount;

    @Schema(description = "总订单数")
    private Long orderCount;

    @Schema(description = "今日订单数")
    private Long dayOrderCount;

    @Schema(description = "本月订单数")
    private Long monthOrderCount;

    @Schema(description = "今日进行中订单数")
    private Long dayTowardCount;

    @Schema(description = "今日已还车订单数")
    private Long dayReturnedCount;

    @Schema(description = "总预估交易金额")
    private BigDecimal amount;

    @Schema(description = "今日预估交易金额")
    private BigDecimal dayAmount;

    @Schema(description = "本月预估交易金额")
    private BigDecimal monthAmount;

    @Schema(description = "车辆总数")
    private Long carTotal;

    @Schema(description = "空闲车辆数")
    private Long carIdleCount;

    @Schema(description = "租赁中车辆数")
    private Long carLeaseCount;

    @Schema(description = "禁用车辆数")
    private Long carDisableCount;

    @Schema(description = "提现待审核数")
    private Long withdrawPendingCount;

    @Schema(description = "商户待审核数")
    private Long shopPendingCount;

    @Schema(description = "实名认证待审核数")
    private Long authPendingCount;

    @Schema(description = "待取车订单数")
    private Long waitPickupCount;

    @Schema(description = "投诉待处理数")
    private Long complaintPendingCount;

    @Schema(description = "待办事项总数")
    private Long todoTotal;
}
