package com.sqx.app.information.lightType.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class LightTypeUpdateBo {

    /**
     * 灯光类型id
     */
    @Schema(description = "灯光类型id")
    private Long lightTypeId;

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
}
