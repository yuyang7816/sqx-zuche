package com.sqx.app.order.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class OrderExamineBo {

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 审核状态 1通过 2拒绝
     */
    @Schema(description = "审核状态 1通过 2拒绝")
    private Integer status;

    /**
     * 审核备注
     */
    @Schema(description = "审核备注")
    private String remark;

    /**
     * 审核的类型:1修改取车地点 2修改租期 3修改还车地点 4续租
     */
    @Schema(description = "审核的类型:1修改取车地点 2修改租期 3修改还车地点 4续租")
    private Integer type;
}
