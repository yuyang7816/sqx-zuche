package com.sqx.app.order.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/19
 */
@Data
public class RentalContractSendBo {

    /**
     * 用户邮箱
     */
    @Schema(description = "用户邮箱")
    private String userEmail;

    /**
     * 租车合同地址(全路径)
     */
    @Schema(description = "租车合同地址(全路径)")
    private String contractUrl;

    /**
     * 店铺Id
     */
    @Schema(description = "店铺Id")
    private Long shopId;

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
}
