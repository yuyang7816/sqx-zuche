package com.sqx.app.coupon.coupon.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/8/14
 */
@Data
public class CouponPointsExchangeBo {

    @Schema(description = "优惠券id")
    private Long couponId;
}
