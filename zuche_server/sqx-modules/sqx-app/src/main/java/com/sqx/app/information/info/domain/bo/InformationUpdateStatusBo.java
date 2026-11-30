package com.sqx.app.information.info.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/14
 */
@Data
public class InformationUpdateStatusBo {

    /**
     * 车辆信息Id
     */
    @Schema(description = "车辆信息Id")
    private Long informationId;

    /**
     * 车辆状态 1空闲 2禁用 3租赁中
     */
    @Schema(description = "车辆状态 1空闲 2禁用 3租赁中")
    private Integer status;
}
