package com.sqx.app.information.brand.domain;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆品牌
 * @TableName car_brand
 */
@TableName(value ="car_brand")
@Data
public class CarBrand implements Serializable {
    /**
     * id
     */
    @Schema(description = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 车辆品牌名称
     */
    @Schema(description = "车辆品牌名称")
    @TableField(value = "brand_name")
    private String brandName;

    /**
     * 品牌图片
     */
    @Schema(description = "品牌图片")
    @TableField(value = "brand_img")
    private String brandImg;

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