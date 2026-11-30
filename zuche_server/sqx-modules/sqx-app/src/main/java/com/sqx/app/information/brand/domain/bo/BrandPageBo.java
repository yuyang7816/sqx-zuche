package com.sqx.app.information.brand.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BrandPageBo extends PageParam {

    /**
     * 车辆品牌名称
     */
    @Schema(description = "车辆品牌名称")
    private String brandName;


    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;
}
