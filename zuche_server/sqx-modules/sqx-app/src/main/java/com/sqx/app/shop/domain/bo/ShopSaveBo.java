package com.sqx.app.shop.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Data
public class ShopSaveBo {
    /**
     * 商户名称
     */
    @Schema(description = "商户名称")
    private String shopName;

    /**
     * 商户地址
     */
    @Schema(description = "商户地址")
    private String shopAddress;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 法人姓名
     */
    @Schema(description = "法人姓名")
    private String userName;

    /**
     * 注册资金
     */
    @Schema(description = "注册资金")
    private BigDecimal capital;

    /**
     * 注册时间
     */
    @Schema(description = "注册时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime registrationTime;

    /**
     * 营业时间
     */
    @Schema(description = "营业时间")
    private String businessHours;

    /**
     * 营业执照正面
     */
    @Schema(description = "营业执照正面")
    private String licenseFront;

    /**
     * 营业执照背面
     */
    @Schema(description = "营业执照背面")
    private String licenseBack;

    /**
     * 企业图片
     */
    @Schema(description = "企业图片")
    private String shopImg;

    /**
     * 省
     */
    @Schema(description = "省")
    private String province;

    /**
     * 市
     */
    @Schema(description = "市")
    private String city;

    /**
     * 区/县
     */
    @Schema(description = "区/县")
    private String district;

    /**
     * 经度
     */
    @Schema(description = "经度")
    private BigDecimal lng;

    /**
     * 纬度
     */
    @Schema(description = "纬度")
    private BigDecimal lat;

    /**
     * 是否支持上门送取 1支持 2不支持
     */
    @Schema(description = "是否支持上门送取 1支持 2不支持")
    private Integer called;

    @Schema(description = "联系方式")
    private String phone;

    @Schema(description = "商户租车合同")
    private String contract;

    @Schema(description = "标签, 逗号分隔")
    private String tags;

    /**
     * 基础服务费
     */
    @Schema(description = "基础服务费")
    private BigDecimal serviceChargePrice;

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

}
