package com.sqx.app.information.info.domain.vo;

import com.sqx.app.information.info.domain.CarInformation;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class InformationInfoVo extends CarInformation {

    /**
     * 语言名称
     */
    @Schema(description = "语言名称")
    private String languageName;

    /**
     * 车辆品牌名称
     */
    @Schema(description = "车辆品牌名称")
    private String brandName;

    /**
     * 车辆型号名称
     */
    @Schema(description = "车辆型号名称")
    private String modelName;

    /**
     * 车辆种类名称
     */
    @Schema(description = "车辆种类名称")
    private String typeName;

    /**
     * 车辆颜色名称
     */
    @Schema(description = "车辆颜色名称")
    private String colorName;

    /**
     * 车辆能源类型名称
     */
    @Schema(description = "车辆能源类型名称")
    private String energyName;

    /**
     * 车辆结构名称
     */
    @Schema(description = "车辆结构名称")
    private String structureName;

    /**
     * 远/近灯光类型名称
     */
    @Schema(description = "远/近灯光类型名称")
    private String lightTypeName;

    /**
     * 轮播图列表
     */
    @Schema(description = "轮播图列表")
    private List<String> slideshowList;

    /**
     * 店铺名称
     */
    @Schema(description = "店铺名称")
    private String shopName;
}
