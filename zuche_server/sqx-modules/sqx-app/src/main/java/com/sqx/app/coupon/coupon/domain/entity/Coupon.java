package com.sqx.app.coupon.coupon.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
@Getter
@Setter
@TableName("coupon")
@Schema(name = "Coupon", description = "优惠券")
public class Coupon implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "优惠券名称")
    @TableField("name")
    private String name;

    @Schema(description = "优惠券描述，如：满300减50")
    @TableField("description")
    private String description;

    @Schema(description = "优惠券图片")
    @TableField("pic")
    private String pic;

    @Schema(description = "类型：0=满减券")
    @TableField("type")
    private Integer type;

    @Schema(description = "状态：0=禁用，1=启用，-1=已过期")
    @TableField("status")
    private Integer status;

    @Schema(description = "面额（元）")
    @TableField("amount")
    private BigDecimal amount;

    @Schema(description = "最低消费金额（满X可用）")
    @TableField("min_amount")
    private BigDecimal minAmount;

    @Schema(description = "发行总数量，0表示不限")
    @TableField("limit_count")
    private Integer limitCount;

    @Schema(description = "每人限领张数")
    @TableField("per_user_limit")
    private Integer perUserLimit;

    /**
     * 领取后有效天数
     */
    @Schema(description = "领取后有效天数")
    @TableField("expire_day")
    private Integer expireDay;

    @Schema(description = "领取方式：0=直接领取，1=注册赠送，2=积分兑换，3=活动赠送，4=邀请奖励，5=会员专享")
    @TableField("issue_type")
    private Integer issueType;

    @Schema(description = "所需积分（仅当 issue_type=2 时有效）")
    @TableField("required_points")
    private Integer requiredPoints;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
