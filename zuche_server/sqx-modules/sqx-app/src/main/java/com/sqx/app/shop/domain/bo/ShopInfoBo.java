package com.sqx.app.shop.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Data
public class ShopInfoBo {

    /**
     * 商户id
     */
    @Schema(description = "商户id")
    private Long shopId;
}
