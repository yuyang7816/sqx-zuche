package com.sqx.app.information.brand.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Data
public class BrandUpdateBo {

    /**
     * 品牌Id
     */
    @Schema(description = "品牌Id")
    private Long brandId;

    /**
     * 车辆品牌名称
     */
    @Schema(description = "车辆品牌名称")
    private String brandName;

    /**
     * 品牌图片
     */
    @Schema(description = "品牌图片")
    private String brandImg;
}
