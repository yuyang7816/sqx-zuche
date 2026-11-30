package com.sqx.app.information.color.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆颜色
 * @TableName car_color
 */
@TableName(value ="car_color")
@Data
public class CarColor implements Serializable {
    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 颜色名称
     */
    @TableField(value = "color_name")
    private String colorName;

    /**
     * 颜色16进制
     */
    @TableField(value = "color_hex")
    private String colorHex;

    /**
     * 颜色图片
     */
    @TableField(value = "color_img")
    private String colorImg;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 语言
     */
    @TableField(value = "language_type")
    private String languageType;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}