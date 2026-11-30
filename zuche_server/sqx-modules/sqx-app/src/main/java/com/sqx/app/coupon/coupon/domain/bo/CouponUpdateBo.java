package com.sqx.app.coupon.coupon.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
@Data
public class CouponUpdateBo {

    @Schema(description = "主键ID")
    private Long id;
    @Schema(description = "优惠券名称")
    private String name;
    @Schema(description = "优惠券描述，如：满300减50")
    private String description;
    @Schema(description = "优惠券图片")
    private String pic;
    @Schema(description = "类型：0=满减券")
    private Integer type;
    @Schema(description = "状态：0=禁用，1=启用，-1=已过期")
    private Integer status;
    @Schema(description = "面额（元）")
    private BigDecimal amount;
    @Schema(description = "最低消费金额（满X可用）")
    private BigDecimal minAmount;
    @Schema(description = "发行总数量，0表示不限")
    private Integer limitCount;
    @Schema(description = "每人限领张数")
    private Integer perUserLimit;
    @Schema(description = "领取后有效天数")
    private Integer expireDay;
    @Schema(description = "领取方式：0=直接领取，1=注册赠送，2=积分兑换，3=活动赠送，4=邀请奖励，5=会员专享")
    private Integer issueType;
    @Schema(description = "所需积分（仅当 issue_type=2 时有效）")
    private Integer requiredPoints;
}
