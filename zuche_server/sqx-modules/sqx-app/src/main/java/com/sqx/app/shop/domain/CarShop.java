package com.sqx.app.shop.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商户信息
 *
 * @TableName car_shop
 */
@TableName(value = "car_shop")
@Data
public class CarShop implements Serializable {
    /**
     * id
     */
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户名称
     */
    @Schema(description = "商户名称")
    @TableField(value = "shop_name")
    private String shopName;

    /**
     * 商户地址
     */
    @Schema(description = "商户地址")
    @TableField(value = "shop_address")
    private String shopAddress;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 法人姓名
     */
    @Schema(description = "法人姓名")
    @TableField(value = "user_name")
    private String userName;

    /**
     * 注册资金
     */
    @Schema(description = "注册资金")
    @TableField(value = "capital")
    private BigDecimal capital;

    /**
     * 注册时间
     */
    @Schema(description = "注册时间")
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationTime;

    /**
     * 营业时间
     */
    @Schema(description = "营业时间")
    @TableField(value = "business_hours")
    private String businessHours;

    /**
     * 营业执照正面
     */
    @Schema(description = "营业执照正面")
    @TableField(value = "license_front")
    private String licenseFront;

    /**
     * 营业执照背面
     */
    @Schema(description = "营业执照背面")
    @TableField(value = "license_back")
    private String licenseBack;

    /**
     * 企业图片
     */
    @Schema(description = "企业图片")
    @TableField(value = "shop_img")
    private String shopImg;

    /**
     * 省
     */
    @Schema(description = "省")
    @TableField(value = "province")
    private String province;

    /**
     * 市
     */
    @Schema(description = "市")
    @TableField(value = "city")
    private String city;

    /**
     * 区/县
     */
    @Schema(description = "区/县")
    @TableField(value = "district")
    private String district;

    /**
     * 经度
     */
    @Schema(description = "经度")
    @TableField(value = "lng")
    private BigDecimal lng;

    /**
     * 纬度
     */
    @Schema(description = "纬度")
    @TableField(value = "lat")
    private BigDecimal lat;

    /**
     * 是否支持上门送取 1支持 2不支持
     */
    @Schema(description = "是否支持上门送取 1支持 2不支持")
    @TableField(value = "called")
    private Integer called;

    /**
     * 商户状态 1待审核 2正常 3已拒绝 4禁用
     */
    @Schema(description = "商户状态 1待审核 2正常 3已拒绝 4禁用")
    @TableField(value = "status")
    private Integer status;

    /**
     * 审核描述
     */
    @Schema(description = "审核描述")
    @TableField(value = "audit_desc")
    private String auditDesc;

    /**
     * 商户租车合同
     */
    @Schema(description = "商户租车合同")
    @TableField(value = "contract")
    private String contract;

    @Schema(description = "联系方式")
    private String phone;

    @Schema(description = "标签, 逗号分隔")
    private String tags;

    /**
     * 基础服务费
     */
    @Schema(description = "基础服务费")
    private BigDecimal serviceChargePrice;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 评分星级
     */
    @Schema(description = "评分星级")
    private BigDecimal evaluateStar;

    /**
     * 评价总数
     */
    @Schema(description = "评价总数")
    private Integer evaluateCount;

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
     * 商家佣金比例
     */
    @Schema(description = "商家佣金比例")
    private String shopCommission;

    /**
     * 商家余额
     */
    @Schema(description = "商家余额")
    @TableField(exist = false)
    private BigDecimal shopMoney;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}