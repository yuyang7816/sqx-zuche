package com.sqx.app.information.lightType.domain.vo;

import com.sqx.app.information.lightType.domain.CarLightType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/13
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class LightTypeInfoVo extends CarLightType {

    /**
     * 语言名称
     */
    @Schema(description = "语言名称")
    private String languageName;
}
