package com.sqx.app.shop.domain.vo;

import com.sqx.app.shop.domain.CarShop;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2026/2/25
 */
@Data
public class ShopByModelGetVo extends CarShop {

    @Schema(description = "日均价格")
    private String price;

    @Schema(description = "座位数")
    private Integer seatNum;

    @Schema(description = "变速箱类型")
    private String gearbox;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "车系名称")
    private String modelName;

    @Schema(description = "会员价")
    private BigDecimal vipPrice;
}
