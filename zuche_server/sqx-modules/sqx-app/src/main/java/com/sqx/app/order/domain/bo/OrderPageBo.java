package com.sqx.app.order.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/19
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OrderPageBo extends PageParam {

    /**
     * 订单类型 1租车订单 2延时订单
     */
    @Schema(description = "订单类型 1租车订单 2延时订单")
    private Integer orderType;

    /**
     * 订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过
     */
    @Schema(description = "订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过")
    private Integer orderStatus;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 店铺id
     */
    @Schema(description = "店铺id")
    private Long shopId;

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;

    /**
     * 订单号
     */
    @Schema(description = "订单号")
    private String orderNo;

    /**
     * 开始时间
     */
    @Schema(description = "开始时间")
    private String startTime;

    /**
     * 结束时间
     */
    @Schema(description = "结束时间")
    private String endTime;

    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String userName;

    /**
     * 店铺名称
     */
    @Schema(description = "店铺名称")
    private String shopName;

    /**
     * 修改审核状态：1通过 2拒绝 3待审核
     */
    @Schema(description = "修改审核状态：1通过 2拒绝 3待审核")
    private Integer isApproval;
}
