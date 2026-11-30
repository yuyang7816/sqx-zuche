package com.sqx.app.sysComplaint.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@TableName("sys_complaint")
@Schema(description = "用户投诉信息")
public class SysComplaint implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 投诉id
     */
    @TableId(value = "complaint_id", type = IdType.AUTO)
    @Schema(description = "投诉id")
    private Long complaintId;

    /**
     * 投诉人id
     */
    @Schema(description = "投诉人id")
    private Long userId;

    /**
     * 订单类型 1订单投诉 2聊天投诉
     */
    @Schema(description = "订单类型 1订单投诉 2聊天投诉")
    private Integer orderType;

    /**
     * 订单号
     */
    @Schema(description = "订单号")
    private String orderNumber;

    /**
     * 被投诉人id(商家id)
     */
    @Schema(description = "被投诉人id(商家id)")
    private Long defendantUserId;

    /**
     * 投诉类型id
     */
    @Schema(description = "投诉类型id")
    private Long illegalId;

    /**
     * 扣款金额
     */
    @Schema(description = "扣款金额")
    private BigDecimal deductMoney;

    /**
     * 违规说明
     */
    @Schema(description = "违规说明")
    private String wrongExplain;

    /**
     * 投诉时间
     */
    @Schema(description = "投诉时间")
    private String complaintTime;

    /**
     * 城市id
     */
    @Schema(description = "城市id")
    private Long cityId;


    /**
     * 本投诉状态（1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝）
     */
    @Schema(description = "本投诉状态（1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝）")
    private Integer complaintState;

    /**
     * 管理员审核理由
     */
    @Schema(description = "管理员审核理由")
    private String auditMessage;

    /**
     * 申诉理由
     */
    @Schema(description = "申诉理由")
    private String appealMessage;


    /**
     * 申诉时间
     */
    @Schema(description = "申诉时间")
    private String appealTime;

    /**
     * 投诉的图片
     */
    @Schema(description = "投诉的图片")
    private String complaintImg;

    /**
     * 违规名称
     */
    @Schema(description = "违规名称")
    @TableField(exist = false)
    private String illegal;

    /**
     * 城市名称
     */
    @Schema(description = "城市名称")
    @TableField(exist = false)
    private String cityName;

    /**
     * 投诉人用户名
     */
    @Schema(description = "投诉人用户名")
    @TableField(exist = false)
    private String userName;

    @Schema(description = "投诉人头像")
    @TableField(exist = false)
    private String userImg;

    /**
     * 被投诉人头像
     */
    @Schema(description = "被投诉人头像")
    @TableField(exist = false)
    private String defendantUserImg;

    /**
     * 被投诉人用户名
     */
    @Schema(description = "被投诉人用户名")
    @TableField(exist = false)
    private String defendantUserName;

    /**
     * 商品id
     */
    @Schema(description = "商品id")
    @TableField(exist = false)
    private Long goodId;

    public SysComplaint() {
    }
}