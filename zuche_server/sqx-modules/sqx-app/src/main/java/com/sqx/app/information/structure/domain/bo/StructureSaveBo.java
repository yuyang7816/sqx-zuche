package com.sqx.app.information.structure.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class StructureSaveBo {

    /**
     * 结构/座位名称
     */
    @Schema(description = "结构/座位名称")
    private String structureName;
}
