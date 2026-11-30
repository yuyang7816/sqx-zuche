package com.sqx.app.verifySheet.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/20
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class VerifySheetPageBo extends PageParam {

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 店铺id
     */
    @Schema(description = "店铺id")
    private Long shopId;

    /**
     * 车辆id
     */
    @Schema(description = "车辆id")
    private Long carInfoId;

    /**
     * 验车单类型 1取车验车单 2还车验车单
     */
    @Schema(description = "验车单类型 1取车验车单 2还车验车单")
    private Integer type;

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;
}