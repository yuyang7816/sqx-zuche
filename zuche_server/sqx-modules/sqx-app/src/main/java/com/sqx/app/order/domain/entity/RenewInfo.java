package com.sqx.app.order.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 续租信息
 * @TableName renew_info
 */
@TableName(value ="renew_info")
@Data
@Schema(description = "续租信息")
public class RenewInfo implements Serializable {
    /**
     * 续租id
     */
    @TableId(type = IdType.AUTO)
    @Schema(description = "续租id")
    private Long id;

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
     * 续租需缴纳金额
     */
    @Schema(description = "续租需缴纳金额")
    private BigDecimal renewPrice;

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;

    /**
     * 支付的订单号
     */
    @Schema(description = "支付的订单号")
    private String orderNumber;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 排序
     */
    @Schema(description = "排序")
    private Integer sort;

    /**
     * 是否支付：1已支付 2未支付
     */
    @Schema(description = "是否支付：1已支付 2未支付")
    private Integer isPay;

    /**
     * 支付方式 1微信app 2微信H5 3微信小程序 4支付宝app 5支付宝H5 6paypal 7stripe-H5 8stripe-App 9余额
     */
    @Schema(description = "支付方式 1微信app 2微信H5 3微信小程序 4支付宝app 5支付宝H5 6paypal 7stripe-H5 8stripe-App 9余额")
    private Integer payType;

    /**
     * 支付时间
     */
    @Schema(description = "支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    /**
     * 续租天数
     */
    @Schema(description = "续租天数")
    private Integer renewDays;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}