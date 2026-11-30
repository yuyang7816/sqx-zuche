package com.sqx.app.information.lightType.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆远/近光灯类型
 * @TableName car_light_type
 */
@TableName(value ="car_light_type")
@Data
public class CarLightType implements Serializable {
    /**
     * id
     */
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 远/近光灯名称
     */
    @Schema(description = "远/近光灯名称")
    @TableField(value = "light_type_name")
    private String lightTypeName;

    /**
     * 图片
     */
    @Schema(description = "图片")
    @TableField(value = "img")
    private String img;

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

    /**
     * 语言
     */
    @Schema(description = "语言")
    @TableField(value = "language_type")
    private String languageType;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}