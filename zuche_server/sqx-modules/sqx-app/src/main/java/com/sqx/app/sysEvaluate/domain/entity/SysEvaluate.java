package com.sqx.app.sysEvaluate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 评价表 用户
 *
 * @TableName sys_evaluate
 */
@Data
@Schema(description = "评价表用户")
public class SysEvaluate implements Serializable {
    /**
     * 主键id
     */
    @Schema(description = "主键id")
    @TableId(value = "evaluate_id", type = IdType.AUTO)
    private Long evaluateId;

    /**
     * 用户id(评分人)
     */
    @Schema(description = "用户id(评分人)")
    private Long userId;

    /**
     * 商家id
     */
    @Schema(description = "商家id")
    private Long shopId;

    /**
     * 评价内容
     */
    @Schema(description = "评价内容")
    private String evaluateMessage;

    /**
     * 评级 1:1星 2:2星 3:3星 4:4星 5:5星
     */
    @Schema(description = "评级 1:1星 2:2星 3:3星 4:4星 5:5星")
    private Integer satisfactionFlag;

    /**
     * 评价时间
     */
    @Schema(description = "评价时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 评价图片
     */
    @Schema(description = "评价图片")
    private String evaluateImg;

    /**
     * 是否已删除0否 -1是
     */
    @Schema(description = "是否已删除0否 -1是")
    private Integer isDelete;

    /**
     * 是否回收订单: 0否 1是
     */
    @Schema(description = "是否回收订单：0否 1是")
    private Integer recycleStatus;

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;

    /**
     * 用户名
     */
    @Schema(description = "用户名")
    @TableField(exist = false)
    private String userName;

    /**
     * 头像
     */
    @Schema(description = "头像")
    @TableField(exist = false)
    private String avatar;

    /**
     * 商品标题
     */
    @Schema(description = "商品标题")
    @TableField(exist = false)
    private String goodsTitle;

    /**
     * 评价审核: 0待审核 1已通过 2未通过
     */
    @Schema(description = "评价审核: 0待审核 1已通过 2未通过")
    private Integer feedbackStatus;

    /**
     * 审核内容
     */
    @Schema(description = "审核内容")
    private String feedbackContent;

    /**
     * 总页数
     */
    @Schema(description = "总页数")
    @TableField(exist = false)
    private Integer total;

    /**
     * type 1商家评价
     */
    @Schema(description = "type 1商家评价")
    @TableField(exist = false)
    private Integer type;


    private static final long serialVersionUID = 1L;
}