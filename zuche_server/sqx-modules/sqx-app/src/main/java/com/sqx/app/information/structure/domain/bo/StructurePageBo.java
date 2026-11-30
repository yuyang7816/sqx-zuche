package com.sqx.app.information.structure.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/13
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class StructurePageBo extends PageParam {

    /**
     * 结构/座位名称
     */
    @Schema(description = "结构/座位名称")
    private String structureName;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
