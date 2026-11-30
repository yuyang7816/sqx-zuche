package com.sqx.app.verifySheet.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class VerifySheetSaveBo {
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
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 里程
     */
    @Schema(description = "里程")
    private Integer mileage;

    /**
     * 油(电)量
     */
    @Schema(description = "油(电)量")
    private Integer oilNum;

    /**
     * 预定时间
     */
    @Schema(description = "预定时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime predeterminedTime;

    /**
     * 实际时间
     */
    @Schema(description = "实际时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime actualTime;

    /**
     * 车辆详情图，逗号分隔
     */
    @Schema(description = "车辆详情图，逗号分隔")
    private String carInfoImg;

    /**
     * 验车图，逗号分隔
     */
    @Schema(description = "验车图，逗号分隔")
    private String verifyImg;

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
