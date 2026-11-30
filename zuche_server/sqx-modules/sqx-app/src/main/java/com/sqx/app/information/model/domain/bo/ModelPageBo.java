package com.sqx.app.information.model.domain.bo;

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
public class ModelPageBo extends PageParam {
    /**
     * 车辆型号名称
     */
    @Schema(description = "车辆型号名称")
    private String modelName;

    /**
     * 品牌id
     */
    @Schema(description = "品牌id")
    private Long brandId;
}
