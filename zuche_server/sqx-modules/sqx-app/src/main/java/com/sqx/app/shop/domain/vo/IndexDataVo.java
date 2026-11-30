package com.sqx.app.shop.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class IndexDataVo {

    /**
     * 总收益
     */
    @Schema(description = "总收益")
    private BigDecimal totalRevenue;

    /**
     * 总车辆
     */
    @Schema(description = "总车辆")
    private Long totalCar;

    /**
     * 订单量
     */
    @Schema(description = "订单量")
    private Long orderNum;

    /**
     * 用户量
     */
    @Schema(description = "用户量")
    private Long userNum;
}
