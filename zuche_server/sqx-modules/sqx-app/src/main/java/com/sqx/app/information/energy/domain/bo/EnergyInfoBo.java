package com.sqx.app.information.energy.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class EnergyInfoBo {

    /**
     * 车辆能源类型id
     */
    @Schema(description = "车辆能源类型id")
    private Long energyId;
}
