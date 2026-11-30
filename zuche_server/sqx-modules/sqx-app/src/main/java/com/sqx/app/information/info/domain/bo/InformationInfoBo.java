package com.sqx.app.information.info.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class InformationInfoBo {

    /**
     * 车辆信息Id
     */
    @Schema(description = "车辆信息Id")
    private Long informationId;
}
