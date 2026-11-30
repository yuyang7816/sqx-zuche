package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/1/9
 */
@Data
public class ShopIndexVO {

    @Schema(description = "收益")
    private BigDecimal amount;

    @Schema(description = "车位")
    private Long space;

    @Schema(description = "订单")
    private Long orders;
}
