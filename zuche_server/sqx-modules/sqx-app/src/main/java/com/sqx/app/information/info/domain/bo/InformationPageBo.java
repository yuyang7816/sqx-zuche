package com.sqx.app.information.info.domain.bo;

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
public class InformationPageBo extends PageParam {
    /**
     * 店铺名称
     */
    @Schema(description = "店铺名称")
    private String shopName;

    /**
     * 车辆品牌id
     */
    @Schema(description = "车辆品牌id")
    private Long brandId;

    /**
     * 车辆型号id
     */
    @Schema(description = "车辆型号id")
    private Long modelId;

    /**
     * 车辆型号名称
     */
    @Schema(description = "车辆型号名称")
    private String modelName;

    /**
     * 车辆种类id
     */
    @Schema(description = "车辆种类id")
    private Long typeId;

    /**
     * 车辆种类名称
     */
    @Schema(description = "车辆种类名称")
    private String typeName;

    /**
     * 车牌号
     */
    @Schema(description = "车牌号")
    private String licencePlate;

    /**
     * 车辆颜色
     */
    @Schema(description = "车辆颜色")
    private Long colorId;

    /**
     * 车辆颜色名称
     */
    @Schema(description = "车辆颜色名称")
    private String colorName;

    /**
     * 车辆能源类型id
     */
    @Schema(description = "车辆能源类型id")
    private Long energyId;

    /**
     * 车辆结构id
     */
    @Schema(description = "车辆结构id")
    private Long structureId;

    /**
     * 座位数量
     */
    @Schema(description = "座位数量")
    private Integer seatNum;

    /**
     * 变速箱
     */
    @Schema(description = "变速箱")
    private String gearbox;

    /**
     * 远/近灯光类型id
     */
    @Schema(description = "远/近灯光类型id")
    private Long lightTypeId;

    /**
     * 蓝牙 1有 2无
     */
    @Schema(description = "蓝牙 1有 2无")
    private Integer bluetooth;

    /**
     * 充电口
     */
    @Schema(description = "充电口")
    private String chargingPort;

    /**
     * 燃油标号
     */
    @Schema(description = "燃油标号")
    private String fuelOil;

    /**
     * 座椅名称
     */
    @Schema(description = "座椅名称")
    private String seatName;

    /**
     * 天窗 1有 2无
     */
    @Schema(description = "天窗 1有 2无")
    private Integer skylight;

    /**
     * 车辆状态 1空闲 2禁用 3租赁中
     */
    @Schema(description = "车辆状态 1空闲 2禁用 3租赁中")
    private Integer status;

    /**
     * 语言
     */
    @Schema(description = "语言")
    private String languageType;

    /**
     * 商户id
     */
    @Schema(description = "商户id")
    private Long shopId;

    /**
     * 价格  1升序  2降序
     */
    @Schema(description = "价格  1升序  2降序")
    private String priceSort;

    /**
     * 品牌名称
     */
    @Schema(description = "品牌名称")
    private String brandName;

    /**
     * 是否上门取送：1是 2否
     */
    @Schema(description = "是否上门取送：1是 2否")
    private Integer isTake;

    /**
     * 是否异地还车：1是 2否
     */
    @Schema(description = "是否异地还车：1是 2否")
    private Integer isBack;

    /**
     * 商户状态 1待审核 2正常 3已拒绝 4禁用
     */
    @Schema(description = "商户状态 1待审核 2正常 3已拒绝 4禁用")
    private Integer shopStatus;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

}
