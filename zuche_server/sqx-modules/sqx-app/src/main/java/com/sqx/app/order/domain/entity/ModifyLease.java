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
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 修改租期相关
 * @TableName modify_lease
 */
@TableName(value ="modify_lease")
@Data
@Schema(description = "修改租期相关")
public class ModifyLease implements Serializable {
    /**
     * 修改的租期id
     */
    @TableId(type = IdType.AUTO)
    @Schema(description = "修改的租期id")
    private Long id;

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;

    /**
     * 修改的取车时间
     */
    @Schema(description = "修改的取车时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime leaseTakeTime;

    /**
     * 修改的还车时间
     */
    @Schema(description = "修改的还车时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime leaseBackTime;

    /**
     * 修改的租借天数
     */
    @Schema(description = "修改的租借天数")
    private Integer leaseDays;

    /**
     * 修改的租赁费用
     */
    @Schema(description = "修改的租赁费用")
    private BigDecimal leaseMoney;

    /**
     * 总原价
     */
    @Schema(description = "总原价")
    private BigDecimal money;

    /**
     * 实际支付费用
     */
    @Schema(description = "实际支付费用")
    private BigDecimal actualMoney;

    /**
     * 支付方式 1微信app 2微信H5 3微信小程序 4支付宝app 5支付宝H5 6paypal 7stripe-H5 8stripe-App 9余额
     */
    @Schema(description = "支付方式 1微信app 2微信H5 3微信小程序 4支付宝app 5支付宝H5 6paypal 7stripe-H5 8stripe-App 9余额")
    private Integer leasePayType;

    /**
     * 是否支付：1是 2否
     */
    @Schema(description = "是否支付：1是 2否")
    private Integer leaseIsPay;

    /**
     * 支付时间
     */
    @Schema(description = "支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime leasePayTime;

    /**
     * 支付订单号
     */
    @Schema(description = "支付订单号")
    private String leaseOrderSn;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createTime;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}