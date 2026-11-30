package com.sqx.app.coupon.coupon.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/8/14
 */
@Data
public class CouponUpdateStatusBo {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "状态：0=禁用，1=启用，-1=已过期")
    @Range(min = -1, max = 1, message = "优惠券状态仅支持：0=禁用，1=启用，-1=已过期")
    private Integer status;
}
