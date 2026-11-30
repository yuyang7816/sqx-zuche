package com.sqx.app.information.type.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆种类
 * @TableName car_type
 */
@TableName(value ="car_type")
@Data
public class CarType implements Serializable {
    /**
     * id
     */
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 车辆种类名称
     */
    @Schema(description = "车辆种类名称")
    @TableField(value = "type_name")
    private String typeName;

    /**
     * 车辆种类图片
     */
    @Schema(description = "车辆种类图片")
    @TableField(value = "type_img")
    private String typeImg;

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