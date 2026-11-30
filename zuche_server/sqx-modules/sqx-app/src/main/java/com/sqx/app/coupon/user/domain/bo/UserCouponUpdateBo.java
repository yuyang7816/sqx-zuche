package com.sqx.app.coupon.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
@Data
public class UserCouponUpdateBo {

    @Schema(description = "")
    private Long id;
    @Schema(description = "用户id")
    private Long userId;
    @Schema(description = "优惠券名称")
    private String couponName;
    @Schema(description = "优惠券图片")
    private String couponImg;
    @Schema(description = "优惠券金额")
    private BigDecimal amount;
    @Schema(description = "优惠券可使用订单最低金额")
    private BigDecimal minAmount;
    @Schema(description = "有效天数")
    private Integer expireDay;
    @Schema(description = "优惠券过期时间")
    private LocalDateTime expireTime;
    @Schema(description = "优惠券使用时间")
    private LocalDateTime useTime;
}
