package com.sqx.app.order.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/9/18
 */
@Data
public class OrderSaveBo {
    /**
     * 订单类型 1租车订单 2延时订单
     */
    @Schema(description = "订单类型 1租车订单 2延时订单")
    private Integer orderType;

    /**
     * 订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过
     */
    @Schema(description = "订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过")
    private Integer orderStatus;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 店铺id
     */
    @Schema(description = "店铺id")
    private Long shopId;

    /**
     * 车辆id
     */
    @Schema(description = "车辆id")
    private Long carInfoId;

    /**
     * 优惠券id
     */
    @Schema(description = "优惠券id")
    private Long couponId;

    /**
     * 取车时间
     */
    @Schema(description = "取车时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime takeTime;

    /**
     * 还车时间
     */
    @Schema(description = "还车时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime backTime;

    /**
     * 取车地点
     */
    @Schema(description = "取车地点")
    private String takeAddress;

    /**
     * 还车地点
     */
    @Schema(description = "还车地点")
    private String backAddress;

    /**
     * 租车费用
     */
    @Schema(description = "租车费用")
    private BigDecimal leasePrice;

    /**
     * 基础服务费
     */
    @Schema(description = "基础服务费")
    private BigDecimal serviceChargePrice;

    /**
     * 订单原价
     */
    @Schema(description = "订单原价")
    private BigDecimal price;

    /**
     * 订单实付价格
     */
    @Schema(description = "订单实付价格")
    private BigDecimal actualPrice;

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
     * 用车人信息id
     */
    @Schema(description = "用车人信息id")
    private Long userInfoId;

    /**
     * 用车人姓名
     */
    @Schema(description = "用车人姓名")
    private String renterName;

    /**
     * 用车人手机号
     */
    @Schema(description = "用车人手机号")
    private String renterPhone;

    /**
     * 用车人身份证号
     */
    @Schema(description = "用车人身份证号")
    private String renterIdentity;

    /**
     * 违章金额
     */
    @Schema(description = "违章金额")
    private BigDecimal fineAmount;

    /**
     * 违章信息图片
     */
    @Schema(description = "违章信息图片")
    private String fineUrl;

    /**
     * 取车经度
     */
    @Schema(description = "取车经度")
    @TableField(value = "take_lng")
    private String takeLng;

    /**
     * 取车纬度
     */
    @Schema(description = "取车纬度")
    @TableField(value = "take_lat")
    private String takeLat;

    /**
     * 修改的取车经度
     */
    @Schema(description = "修改的取车经度")
    @TableField(value = "update_take_lng")
    private String updateTakeLng;

    /**
     * 修改的取车纬度
     */
    @Schema(description = "修改的取车纬度")
    @TableField(value = "update_take_lat")
    private String updateTakeLat;

    /**
     * 还车经度
     */
    @Schema(description = "还车经度")
    @TableField(value = "back_lng")
    private String backLng;

    /**
     * 还车纬度
     */
    @Schema(description = "还车纬度")
    @TableField(value = "back_lat")
    private String backLat;

    /**
     * 修改还车的经度
     */
    @Schema(description = "修改还车的经度")
    @TableField(value = "update_back_lng")
    private String updateBackLng;

    /**
     * 修改还车的纬度
     */
    @Schema(description = "修改还车的纬度")
    @TableField(value = "update_back_lat")
    private String updateBackLat;

    /**
     * 审核备注
     */
    @Schema(description = "审核备注")
    private String remark;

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
     * 店铺名称
     */
    @Schema(description = "店铺名称")
    private String shopName;

    /**
     * 车型名称
     */
    @Schema(description = "车型名称")
    private String modelName;

    /**
     * 车的品牌名称
     */
    @Schema(description = "车的品牌名称")
    private String brandName;

    /**
     * 优惠券金额
     */
    @Schema(description = "优惠券金额")
    @TableField(value = "coupon_money")
    private BigDecimal couponMoney;

    /**
     * 平台佣金
     */
    @Schema(description = "平台佣金")
    @TableField(value = "platform_commission")
    private BigDecimal platformCommission;
}
