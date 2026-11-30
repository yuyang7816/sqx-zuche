package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/1/9
 */
@Data
public class ShopProfitVO {

    @Schema(description = "可提现金额")
    private BigDecimal currAmount;

    @Schema(description = "今日预估收益")
    private BigDecimal todayAmount;

    @Schema(description = "本月预估收益")
    private BigDecimal monthAmount;

    @Schema(description = "本年预估收益")
    private BigDecimal yearAmount;
}
