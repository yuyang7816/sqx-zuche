package com.sqx.app.payDetails.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户支付详情
 *
 * @author sqx
 * @since 2025-02-19 15:47:10
 */
@Getter
@Setter
@TableName("pay_details")
@Schema(name = "PayDetails", description = "用户支付详情")
public class PayDetails implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "充值id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "用户id(代理商id)")
    @TableField("user_id")
    private Long userId;

    /**
     * 1微信 1app微信 2微信公众号 3微信小程序 4支付宝app支付  5支付宝H5支付 6余额
     */
    @Schema(description = "1微信 1app微信 2微信公众号 3微信小程序 4支付宝app支付  5支付宝H5支付 6余额")
    @TableField("platform")
    private String platform;

    @Schema(description = "交易类型 H5 APP MWEB QRCODE")
    @TableField("trade_type")
    private String tradeType;

    @Schema(description = "订单编号")
    @TableField("order_no")
    private String orderNo;

    @Schema(description = "第三方平台支付流水号")
    @TableField("trade_no")
    private String tradeNo;

    @Schema(description = "金额")
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 业务类型 1正常订单 2修改租期订单 3续租订单 4会员订单 5充值订单
     */
    @Schema(description = "业务类型 1正常订单 2修改租期订单 3续租订单 4会员订单 5充值订单")
    @TableField("business_type")
    private Integer businessType;

    /**
     * 0待支付 1支付成功 2失败 3退款
     */
    @Schema(description = "0待支付 1支付成功 2失败 3退款")
    @TableField("state")
    private Integer state;

    @Schema(description = "支付时间")
    @TableField("pay_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    @Schema(description = "备注")
    @TableField("remark")
    private String remark;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(exist = false)
    private LocalDateTime updateTime;

    @Schema(description = "扩展字段 店铺id等")
    @TableField("extend")
    private String extend;

    /**
     * 关联id
     */
    @Schema(description = "关联id")
    private Long relationId;

}
