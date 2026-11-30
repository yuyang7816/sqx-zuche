package com.sqx.app.information.energy.domain.bo;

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
public class EnergyPageBo extends PageParam {

    /**
     * 能源名称
     */
    @Schema(description = "能源名称")
    private String energyName;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
