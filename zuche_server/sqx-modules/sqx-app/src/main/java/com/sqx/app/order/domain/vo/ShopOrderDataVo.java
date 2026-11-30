package com.sqx.app.order.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class ShopOrderDataVo {

    /**
     * 待取车订单数量
     */
    @Schema(description = "待取车订单数量")
    private Long waitPickupCarNum;

    /**
     * 进行中订单数量
     */
    @Schema(description = "进行中订单数量")
    private Long towardNum;

    /**
     * 已还车订单数量
     */
    @Schema(description = "已还车订单数量")
    private Long returnedCarNum;

    /**
     * 已取消订单数量
     */
    @Schema(description = "已取消订单数量")
    private Long canceledNum;

    /**
     * 续时订单
     */
    @Schema(description = "续时订单")
    private Long renewalNum;

    /**
     * 修改还车地点的订单数量
     */
    @Schema(description = "修改还车地点的订单数量")
    private Long updateReturnedCarNum;

    /**
     * 修改取车地点的订单数量
     */
    @Schema(description = "修改取车地点的订单数量")
    private Long updateTakeCarNum;

    /**
     * 修改取还时间的订单数量
     */
    @Schema(description = "修改取还时间的订单数量")
    private Long updateTakeAndReturnTimeNum;

}
