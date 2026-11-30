package com.sqx.app.information.model.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Data
public class ModelSaveBo {

    /**
     * 车辆型号名称
     */
    @Schema(description = "车辆型号名称")
    private String modelName;

    /**
     * 车辆型号图片
     */
    @Schema(description = "车辆型号图片")
    private String modelImg;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
