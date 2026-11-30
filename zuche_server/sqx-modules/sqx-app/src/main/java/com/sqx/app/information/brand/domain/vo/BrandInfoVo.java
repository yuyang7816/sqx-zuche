package com.sqx.app.information.brand.domain.vo;

import com.sqx.app.information.brand.domain.CarBrand;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BrandInfoVo extends CarBrand {

    /**
     * 语言名称
     */
    @Schema(description = "语言名称")
    private String languageName;
}
