package com.sqx.app.information.brand.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Data
public class BrandInfoBo {

    /**
     * 品牌Id
     */
    @Schema(description = "品牌Id")
    private Long brandId;
}
