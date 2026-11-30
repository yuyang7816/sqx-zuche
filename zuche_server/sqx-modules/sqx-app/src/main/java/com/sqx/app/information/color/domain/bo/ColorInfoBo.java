package com.sqx.app.information.color.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/12
 */
@Data
public class ColorInfoBo {

    /**
     * 颜色id
     */
    @Schema(description = "颜色id")
    private Long colorId;
}
