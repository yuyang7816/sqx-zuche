package com.sqx.app.information.color.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/12
 */
@Data
public class ColorSaveBo {

    /**
     * 颜色名称
     */
    @Schema(description = "颜色名称")
    private String colorName;

    /**
     * 颜色16进制
     */
    @Schema(description = "颜色16进制")
    private String colorHex;

    /**
     * 颜色图片
     */
    @Schema(description = "颜色图片")
    private String colorImg;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
