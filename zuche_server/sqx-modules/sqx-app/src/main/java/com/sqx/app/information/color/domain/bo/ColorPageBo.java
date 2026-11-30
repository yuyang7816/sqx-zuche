package com.sqx.app.information.color.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/12
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ColorPageBo extends PageParam {
    /**
     * 颜色名称
     */
    @Schema(description = "颜色名称")
    private String colorName;

    /**
     * 颜色16进制
     */
    @Schema(description = "颜色16进制")
    private String colorHex;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
