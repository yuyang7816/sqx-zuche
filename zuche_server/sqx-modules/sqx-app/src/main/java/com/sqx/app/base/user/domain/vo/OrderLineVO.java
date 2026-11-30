package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author chengming
 * @since 2026/3/16
 */
@Data
public class OrderLineVO {

    /**
     * 日期
     */
    @Schema(description = "日期")
    private List<String> xDates;

    /**
     * 总订单数
     */
    @Schema(description = "总订单数")
    private List<Long> totals;

    /**
     * 按日预估交易金额（待取车/进行中/已还车）
     */
    @Schema(description = "按日预估交易金额")
    private List<BigDecimal> amounts;

    /**
     * 待付款
     */
    // 0. 待付款
    @Schema(description = "待付款 (UNPAID)")
    private List<Long> unpaidCounts;

    /**
     * 待取车
     */
    // 1. 待取车
    @Schema(description = "待取车 (WAITING_FOR_SHIPMENT)")
    private List<Long> waitingForShipmentCounts;

    /**
     * 进行中
     */
    // 2. 进行中
    @Schema(description = "进行中 (SHIPPED)")
    private List<Long> shippedCounts;

    /**
     * 已完成
     */
    // 3. 已完成
    @Schema(description = "已完成 (COMPLETED)")
    private List<Long> completedCounts;

    /**
     * 已评价
     */
    // 10. 已评价
    @Schema(description = "已评价 (COMMENT)")
    private List<Long> commentCounts;

    /**
     * 已取消订单
     */
    // 5. 已取消订单
    @Schema(description = "已取消订单 (INVALID)")
    private List<Long> invalidCounts;

    // 4. 已关闭
//    @Schema(description = "已关闭 (CLOSED)")
//    private List<Long> closedCounts;



    // 6. 申请退款
//    @Schema(description = "申请退款 (REFUND_APPLY)")
//    private List<Long> refundApplyCounts;

    // 7. 已退款
//    @Schema(description = "已退款 (REFUNDED)")
//    private List<Long> refundedCounts;

    // 8. 待完成
//    @Schema(description = "待完成 (WAIT_COMPLETE)")
//    private List<Long> waitCompleteCounts;

    // 9. 已取消
//    @Schema(description = "已取消 (CANCEL)")
//    private List<Long> cancelCounts;


}
