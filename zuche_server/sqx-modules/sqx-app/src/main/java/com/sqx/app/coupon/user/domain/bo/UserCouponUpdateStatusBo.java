package com.sqx.app.coupon.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/8/14
 */
@Data
public class UserCouponUpdateStatusBo {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "优惠券状态 0正常  1已使用  2已失效")
    @Range(min = 0, max = 2, message = "优惠券状态仅支持：0（正常）、1（已使用）、2（已失效）")
    private Integer status;
}
