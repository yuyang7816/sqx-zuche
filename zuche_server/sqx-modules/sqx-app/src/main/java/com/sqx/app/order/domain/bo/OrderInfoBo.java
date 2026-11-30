package com.sqx.app.order.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/19
 */
@Data
public class OrderInfoBo {

    /**
     * 订单Id
     */
    @Schema(description = "订单Id")
    private Long orderId;

    /**
     * 用户Id
     */
    @Schema(description = "用户Id")
    private Long userId;
}
