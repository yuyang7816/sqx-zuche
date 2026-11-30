package com.sqx.app.information.energy.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class EnergySaveBo {

    /**
     * 能源名称
     */
    @Schema(description = "能源名称")
    private String energyName;
}
