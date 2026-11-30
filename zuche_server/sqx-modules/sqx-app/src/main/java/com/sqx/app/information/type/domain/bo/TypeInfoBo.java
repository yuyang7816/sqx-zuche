package com.sqx.app.information.type.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class TypeInfoBo {

    /**
     * 车辆种类id
     */
    @Schema(description = "车辆种类id")
    private Long typeId;
}
