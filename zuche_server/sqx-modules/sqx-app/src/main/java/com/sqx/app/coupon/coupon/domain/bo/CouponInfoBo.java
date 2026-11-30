package com.sqx.app.coupon.coupon.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
@Data
public class CouponInfoBo {

    @Schema(description = "主键ID")
    @NotNull(message = "id不能为空")
    private Long id;

}
