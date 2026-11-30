package com.sqx.app.information.type.domain.vo;

import com.sqx.app.information.type.domain.CarType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/13
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class TypeInfoVo extends CarType {

    /**
     * 语言名称
     */
    @Schema(description = "语言名称")
    private String languageName;
}
