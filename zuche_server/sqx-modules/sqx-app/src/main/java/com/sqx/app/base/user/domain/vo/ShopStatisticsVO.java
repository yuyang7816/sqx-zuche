package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/3/17
 */
@Data
public class ShopStatisticsVO {

    @Schema(description = "商户名称")
    private String shopName;

    @Schema(description = "商户地址")
    private String shopAddress;

    @Schema(description = "收益")
    private BigDecimal amount;

    /**
     * 商户状态 1待审核 2正常 3已拒绝 4禁用
     */
    @Schema(description = "商户状态 1待审核 2正常 3已拒绝 4禁用")
    private Integer status;
}
