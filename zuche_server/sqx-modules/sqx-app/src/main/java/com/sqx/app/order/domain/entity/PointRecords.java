package com.sqx.app.order.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 积分记录表
 *
 * @TableName point_records
 */
@TableName(value = "point_records")
@Data
@Schema(description = "积分记录表")
public class PointRecords implements Serializable {
    /**
     * 积分变化明细id
     */
    @TableId(type = IdType.AUTO)
    @Schema(description = "积分变化明细id")
    private Long id;

    /**
     * 积分数量
     */
    @Schema(description = "积分数量")
    private Integer pointsAmount;

    /**
     * 1增 2减
     */
    @Schema(description = "1增 2减")
    private Integer pointsType;

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 积分描述
     */
    @Schema(description = "积分描述")
    private String pointDescription;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 页码
     */
    @Schema(description = "页码")
    @TableField(exist = false)
    private Long page;

    /**
     * 条数
     */
    @Schema(description = "条数")
    @TableField(exist = false)
    private Long limit;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}