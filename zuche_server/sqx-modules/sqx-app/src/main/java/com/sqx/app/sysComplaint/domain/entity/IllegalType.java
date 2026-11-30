package com.sqx.app.sysComplaint.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Schema(description = "illegal_type")
public class IllegalType implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    @Schema(description = "投诉类型id")
    private Long id;


    @Schema(description = "投诉类型")
    private String illegal;

    @Schema(description = "该投诉罚款金额")
    private BigDecimal forfeitMoney;

    public IllegalType() {
    }
}