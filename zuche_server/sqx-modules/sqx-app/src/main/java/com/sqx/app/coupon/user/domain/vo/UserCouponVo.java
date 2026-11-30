package com.sqx.app.coupon.user.domain.vo;

import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserCouponVo extends UserCoupon{

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "头像")
    private String avatar;
}
