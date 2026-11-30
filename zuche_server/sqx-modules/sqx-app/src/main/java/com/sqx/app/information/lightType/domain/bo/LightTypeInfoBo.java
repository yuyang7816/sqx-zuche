package com.sqx.app.information.lightType.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class LightTypeInfoBo {

    /**
     * 灯光类型id
     */
    @Schema(description = "灯光类型id")
    private Long lightTypeId;
}
