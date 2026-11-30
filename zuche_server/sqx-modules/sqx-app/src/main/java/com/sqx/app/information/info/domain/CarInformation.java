package com.sqx.app.information.info.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 车辆信息
 * @TableName car_information
 */
@TableName(value ="car_information")
@Data
public class CarInformation implements Serializable {
    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 店铺id
     */
    @TableField(value = "shop_id")
    private Long shopId;

    /**
     * 车辆品牌id
     */
    @TableField(value = "brand_id")
    private Long brandId;

    /**
     * 车辆型号id
     */
    @TableField(value = "model_id")
    private Long modelId;

    /**
     * 车辆种类id
     */
    @TableField(value = "type_id")
    private Long typeId;

    /**
     * 车牌号
     */
    @TableField(value = "licence_plate")
    private String licencePlate;

    /**
     * 车辆颜色
     */
    @TableField(value = "color_id")
    private Long colorId;

    /**
     * 车辆能源类型id
     */
    @TableField(value = "energy_id")
    private Long energyId;

    /**
     * 车辆结构id
     */
    @TableField(value = "structure_id")
    private Long structureId;

    /**
     * 座位数量
     */
    @TableField(value = "seat_num")
    private Integer seatNum;

    /**
     * 变速箱
     */
    @TableField(value = "gearbox")
    private String gearbox;

    /**
     * 远/近灯光类型id
     */
    @TableField(value = "light_type_id")
    private Long lightTypeId;

    /**
     * 蓝牙 1有 2无
     */
    @TableField(value = "bluetooth")
    private Integer bluetooth;

    /**
     * 充电口
     */
    @TableField(value = "charging_port")
    private String chargingPort;

    /**
     * 燃油标号
     */
    @TableField(value = "fuel_oil")
    private String fuelOil;

    /**
     * 座椅名称
     */
    @TableField(value = "seat_name")
    private String seatName;

    /**
     * 天窗 1有 2无
     */
    @TableField(value = "skylight")
    private Integer skylight;

    /**
     * 封面图
     */
    @TableField(value = "cover")
    private String cover;

    /**
     * 油箱容量
     */
    private String tankCapacity;

    /**
     * 日均价格
     */
    private String price;

    /**
     * 轮播图 逗号分隔
     */
    @TableField(value = "slideshow")
    private String slideshow;

    /**
     * 车辆状态 1空闲 2禁用 3租赁中
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 车辆押金
     */
    @Schema(description = "车辆押金")
    @TableField(value = "deposit_price")
    private BigDecimal depositPrice;

    /**
     * 违章押金
     */
    @Schema(description = "违章押金")
    @TableField(value = "violation_rule_deposit_price")
    private BigDecimal violationRuleDepositPrice;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 会员价
     */
    @Schema(description = "会员价")
    @TableField(value = "vip_price")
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


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}