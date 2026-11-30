package com.sqx.app.order.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class ShopOrderDataBo {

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
}
