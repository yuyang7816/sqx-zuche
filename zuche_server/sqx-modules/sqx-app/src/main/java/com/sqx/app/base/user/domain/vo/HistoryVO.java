package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/21
 */
@Data
public class HistoryVO {

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "订单ID")
    private String orderId;

    @Schema(description = "车位/空间标识")
    private String space;

    @Schema(description = "预约开始时间")
    private String startTime;

    @Schema(description = "预约结束时间")
    private String endTime;

    @Schema(description = "订单状态")
    private String orderStatus;

    @Schema(description = "入场时间")
    private String entryTime;

    @Schema(description = "离场时间")
    private String outTime;

    @Schema(description = "车牌号码")
    private String licenseNumber;
}
