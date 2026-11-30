package com.sqx.app.information.lightType.domain.bo;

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
public class LightTypePageBo extends PageParam {

    /**
     * 远/近光灯名称
     */
    @Schema(description = "远/近光灯名称")
    private String lightTypeName;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
