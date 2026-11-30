package com.sqx.app.coupon.coupon.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CouponPageBo extends PageParam {

    @Schema(description = "用户id", hidden = true)
    private Long userId;

    @Schema(description = "类型：0=满减券")
    private Integer type;

    @Schema(description = "状态：0=禁用，1=启用，-1=已过期")
    private Integer status;

    @Schema(description = "领取方式：0=直接领取，1=注册赠送，2=积分兑换，3=活动赠送，4=邀请奖励，5=会员专享")
    private Integer issueType;
}
