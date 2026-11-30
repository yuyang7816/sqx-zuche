package com.sqx.app.information.model.domain.vo;

import com.sqx.app.information.model.domain.CarModel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ModelInfoVo extends CarModel {

    /**
     * 语言名称
     */
    @Schema(description = "语言名称")
    private String languageName;
}
