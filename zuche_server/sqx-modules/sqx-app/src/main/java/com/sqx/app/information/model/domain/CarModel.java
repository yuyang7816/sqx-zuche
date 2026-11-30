package com.sqx.app.information.model.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆型号
 * @TableName car_model
 */
@TableName(value ="car_model")
@Data
public class CarModel implements Serializable {
    /**
     * id
     */
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "品牌ID")
    private Long brandId;

    /**
     * 车辆型号名称
     */
    @Schema(description = "车辆型号名称")
    @TableField(value = "model_name")
    private String modelName;

    /**
     * 车辆型号图片
     */
    @Schema(description = "车辆型号图片")
    @TableField(value = "model_img")
    private String modelImg;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}