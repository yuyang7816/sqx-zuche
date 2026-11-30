package com.sqx.app.information.lightType.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class LightTypeSaveBo {

    /**
     * 远/近光灯名称
     */
    @Schema(description = "远/近光灯名称")
    private String lightTypeName;

    /**
     * 图片
     */
    @Schema(description = "图片")
    private String img;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
