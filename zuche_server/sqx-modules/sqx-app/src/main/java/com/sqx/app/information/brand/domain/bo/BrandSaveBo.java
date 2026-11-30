package com.sqx.app.information.brand.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Data
public class BrandSaveBo {

    /**
     * 车辆品牌名称
     */
    @Schema(description = "车辆品牌名称")
    private String brandName;

    /**
     * 车辆品牌图片
     */
    @Schema(description = "车辆品牌图片")
    private String brandImg;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
