package com.sqx.app.information.info.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/14
 */
@Data
public class CarNumBo {

    /**
     * 店铺Id
     */
    @Schema(description = "店铺Id")
    private Long shopId;
}
