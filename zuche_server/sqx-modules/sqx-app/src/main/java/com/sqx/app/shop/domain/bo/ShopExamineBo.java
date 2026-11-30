package com.sqx.app.shop.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Data
public class ShopExamineBo {
    /**
     * 商铺id
     */
    @Schema(description = "商铺id")
    private Long shopId;

    /**
     * 审核状态 1待审核 2通过 3拒绝
     */
    @Schema(description = "审核状态 1待审核 2通过 3拒绝")
    private Integer status;

    /**
     * 通过/拒绝原因
     */
    @Schema(description = "通过/拒绝原因")
    private String reason;
}
