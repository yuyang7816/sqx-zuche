package com.sqx.app.base.user.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户钱包明细
 * @TableName user_money_details
 */
@TableName(value ="user_money_details")
@Data
@Schema(description = "用户分佣钱包明细（只分佣用）")
public class UserMoneyDetails implements Serializable {
    /**
     * 钱包详情id
     */
    @TableId(type = IdType.AUTO)
    @Schema(description = "钱包详情id")
    private Long id;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 邀请用户id
     */
    @Schema(description = "邀请用户id")
    private Long byUserId;

    /**
     * 标题
     */
    @Schema(description = "标题")
    private String title;

    /**
     * 用途 0充值余额 1支付订单 3下级分成 4退款 5信用分 6金币
     */
    @Schema(description = "用途 0充值余额 1支付订单 3下级分成 4退款 5信用分 6金币")
    private Integer classify;

    /**
     * 类型 1增加 2减少
     */
    @Schema(description = "类型 1增加 2减少")
    private Integer type;

    /**
     * 状态 1待支付 2已到账 3取消
     */
    @Schema(description = "状态 1待支付 2已到账 3取消")
    private Integer state;

    /**
     * 金额
     */
    @Schema(description = "金额")
    private BigDecimal money;

    /**
     * 内容
     */
    @Schema(description = "内容")
    private String content;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private String createTime;

    /**
     * 1一级 2二级
     */
    @Schema(description = "1一级 2二级")
    private Integer userLevel;

    /**
     * 关联id
     */
    @Schema(description = "关联id")
    private Long relationId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}