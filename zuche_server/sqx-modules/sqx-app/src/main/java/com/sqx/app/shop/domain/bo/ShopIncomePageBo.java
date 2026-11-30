package com.sqx.app.shop.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 店铺收益明细分页
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ShopIncomePageBo extends PageParam {

    @Schema(description = "店铺id")
    private Long shopId;

    @Schema(description = "用户id", hidden = true)
    private Long userId;
}
