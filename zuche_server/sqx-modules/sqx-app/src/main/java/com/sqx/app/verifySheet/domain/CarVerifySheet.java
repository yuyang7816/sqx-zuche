package com.sqx.app.verifySheet.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 验车单
 * @TableName car_verify_sheet
 */
@TableName(value ="car_verify_sheet")
@Data
public class CarVerifySheet implements Serializable {
    /**
     * id
     */
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 店铺id
     */
    @Schema(description = "店铺id")
    @TableField(value = "shop_id")
    private Long shopId;

    /**
     * 车辆id
     */
    @Schema(description = "车辆id")
    @TableField(value = "car_info_id")
    private Long carInfoId;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 里程
     */
    @Schema(description = "里程")
    @TableField(value = "mileage")
    private Integer mileage;

    /**
     * 油(电)量
     */
    @Schema(description = "油(电)量")
    @TableField(value = "oil_num")
    private Integer oilNum;

    /**
     * 预定时间
     */
    @Schema(description = "预定时间")
    @TableField(value = "predetermined_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime predeterminedTime;

    /**
     * 实际时间
     */
    @Schema(description = "实际时间")
    @TableField(value = "actual_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime actualTime;

    /**
     * 车辆详情图，逗号分隔
     */
    @Schema(description = "车辆详情图，逗号分隔")
    @TableField(value = "car_info_img")
    private String carInfoImg;

    /**
     * 验车图，逗号分隔
     */
    @Schema(description = "验车图，逗号分隔")
    @TableField(value = "verify_img")
    private String verifyImg;

    /**
     * 验车单类型 1取车验车单 2还车验车单
     */
    @Schema(description = "验车单类型 1取车验车单 2还车验车单")
    @TableField(value = "type")
    private Integer type;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    @TableField(value = "order_id")
    private Long orderId;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}