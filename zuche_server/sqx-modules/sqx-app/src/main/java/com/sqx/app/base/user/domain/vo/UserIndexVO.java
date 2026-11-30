package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/1/9
 */
@Data
public class UserIndexVO {

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "优惠券数量")
    private Long couponNum;

    @Schema(description = "足迹")
    private Long his;

    @Schema(description = "代金券数量")
    private Long voucherNum;
}
