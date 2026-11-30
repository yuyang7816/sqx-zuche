package com.sqx.app.coupon.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/4/13 10:27
 */
@Data
@Schema(description = "赠送优惠券")
public class UserCouponSendBo {

    @Schema(description = "用户ids")
    private String userIds;

    @Schema(description = "优惠券id")
    private Long couponId;

    @Schema(description = "优惠券数量")
    private Integer num;
}
