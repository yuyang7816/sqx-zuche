package com.sqx.app.information.info.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Data
public class InformationUpdateBo {

    /**
     * 车辆信息Id
     */
    @Schema(description = "车辆信息Id")
    private Long informationId;

    /**
     * 店铺id
     */
    @Schema(description = "店铺id")
    private Long shopId;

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
     * 车辆种类id
     */
    @Schema(description = "车辆种类id")
    private Long typeId;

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
     * 封面图
     */
    @Schema(description = "封面图")
    private String cover;

    /**
     * 轮播图 逗号分隔
     */
    @Schema(description = "轮播图 逗号分隔")
    private String slideshow;

    /**
     * 油箱容量
     */
    @Schema(description = "油箱容量")
    private String tankCapacity;

    /**
     * 日均价格
     */
    @Schema(description = "日均价格")
    private String price;

    /**
     * 车辆押金
     */
    @Schema(description = "车辆押金")
    private BigDecimal depositPrice;

    /**
     * 违章押金
     */
    @Schema(description = "违章押金")
    private BigDecimal violationRuleDepositPrice;

    /**
     * 会员价
     */
    @Schema(description = "会员价")
    private BigDecimal vipPrice;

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

}
