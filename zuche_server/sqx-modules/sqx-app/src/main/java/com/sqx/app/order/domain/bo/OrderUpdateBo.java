package com.sqx.app.order.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class OrderUpdateBo {

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 取车时间
     */
    @Schema(description = "取车时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime takeTime;

    /**
     * 取车地点
     */
    @Schema(description = "取车地点")
    private String takeAddress;

    /**
     * 还车时间
     */
    @Schema(description = "还车时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime backTime;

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
     * 修改的取车地点
     */
    @Schema(description = "修改的取车地点")
    @TableField(value = "update_take_address")
    private String updateTakeAddress;

    /**
     * 修改的还车地点
     */
    @Schema(description = "修改的还车地点")
    @TableField(value = "update_back_address")
    private String updateBackAddress;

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
     * 租车费用
     */
    @TableField(value = "lease_price")
    private BigDecimal leasePrice;

    /**
     * 订单原价
     */
    @TableField(value = "price")
    private BigDecimal price;

    /**
     * 订单实付价格
     */
    @TableField(value = "actual_price")
    private BigDecimal actualPrice;

    /**
     * 审核备注
     */
    @Schema(description = "审核备注")
    private String remark;

    /**
     * 商家id
     */
    @Schema(description = "商家id")
    private Long shopId;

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
     * 优惠券id
     */
    @Schema(description = "优惠券id")
    private Long couponId;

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
