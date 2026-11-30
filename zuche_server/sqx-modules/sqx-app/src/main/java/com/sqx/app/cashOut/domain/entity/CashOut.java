package com.sqx.app.cashOut.domain.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelIgnore;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 提现申请
 *
 * @author fang
 * @date 2020/7/8
 */
@Data
@TableName("cash_out")
@Schema(description = "提现申请")
public class CashOut implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 申请提现id
     */
    @Excel(name = "编号", orderNum = "1")
    @TableId(type = IdType.INPUT)
    @Schema(description = "申请提现id")
    private Long id;

    /**
     * 申请时间
     */
    @Excel(name = "申请时间", width = 35, orderNum = "10")
    @Schema(description = "申请时间")
    private String createAt;

    /**
     * 转账时间
     */
    @Excel(name = "转账/拒绝时间", width = 35, orderNum = "11")
    @Schema(description = "转账时间")
    private String outAt;

    /**
     * 提现金额
     */
    @Excel(name = "提现金额", orderNum = "7")
    @Schema(description = "提现金额")
    private String money;

    /**
     * 是否转账
     */
    //表示不导出当前字段
    @ExcelIgnore
    @Excel(name = "是否转账")
    @Schema(description = "是否转账")
    private Boolean isOut;

    /**
     * 会员编号
     */
    //表示不导出当前字段
    @ExcelIgnore
    @Excel(name = "会员编号")
    @Schema(description = "会员编号")
    private String relationId;

    /**
     * 用户id
     */
    @ExcelIgnore
    @Excel(name = "用户id")
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 支付宝账号
     */
    @Excel(name = "支付宝账号", width = 15, orderNum = "3")
    @Schema(description = "支付宝账号")
    private String zhifubao;

    /**
     * 支付宝姓名
     */
    @Excel(name = "支付宝姓名", width = 15, orderNum = "4")
    @Schema(description = "支付宝姓名")
    private String zhifubaoName;

    /**
     * 订单编号
     */
    @Excel(name = "转账订单号", width = 30, orderNum = "12")
    @Schema(description = "订单编号")
    private String orderNumber;

    /**
     * 状态 0待转账 1成功 -1退款
     */
    @Excel(name = "状态", replace = {"待转账_0", "已转账_1", "已拒绝_-1"}, orderNum = "8")
    @Schema(description = "状态 0待转账 1成功 -1退款")
    private Integer state;

    /**
     * 原因
     */
    @Excel(name = "拒绝原因", orderNum = "9")
    @Schema(description = "拒绝原因")
    private String refund;

    /**
     * 手续费
     */
    @ExcelIgnore
    @Excel(name = "手续费")
    @Schema(description = "手续费")
    private Double rate;

    /**
     * 提现方式 1支付宝 2微信小程序  3微信公众号
     */
    @Excel(name = "提现方式", replace = {"_null", "支付宝_1", "微信小程序_2", "微信公众号_3"}, orderNum = "6")
    @Schema(description = "提现方式 1支付宝 2微信小程序  3微信公众号")
    private Integer classify;
    /**
     * 微信手动图片
     */
    @Excel(name = "收款二维码", orderNum = "5")
    @Schema(description = "收款二维码")
    private String wxImg;

    @TableField(exist = false)
    @Excel(name = "提现用户手机号", width = 30, orderNum = "2")
    @Schema(description = "提现用户手机号")
    private String phone;

    /**
     * 提现账户：1用户 2商户
     */
    @Excel(name = "提现账户", replace = {"用户_1", "商户_2"}, orderNum = "2")
    @Schema(description = "提现账户：1用户 2商户")
    private Integer type;

    @TableField(exist = false)
    @Excel(name = "用户昵称", width = 15, orderNum = "1")
    @Schema(description = "用户昵称")
    private String userName;

    @TableField(exist = false)
    @Schema(description = "商户id")
    private Long shopId;

}