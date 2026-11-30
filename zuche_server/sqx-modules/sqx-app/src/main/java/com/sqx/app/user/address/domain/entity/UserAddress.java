package com.sqx.app.user.address.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户地址
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 10:12:21
 */
@Getter
@Setter
@TableName("user_address")
@Schema(name = "UserAddress", description = "用户地址")
public class UserAddress implements Serializable {

    private static final long serialVersionUID = 1L;
    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "关联用户ID")
    @TableField("user_id")
    private Long userId;

    @Schema(description = "姓名")
    @TableField("receiver_name")
    private String receiverName;

    @Schema(description = "手机号")
    @TableField("receiver_phone")
    private String receiverPhone;

    @Schema(description = "省份编码")
    @TableField("province_code")
    private String provinceCode;

    @Schema(description = "城市编码")
    @TableField("city_code")
    private String cityCode;

    @Schema(description = "区县编码")
    @TableField("district_code")
    private String districtCode;

    @Schema(description = "省份")
    @TableField("province")
    private String province;

    @Schema(description = "城市")
    @TableField("city")
    private String city;

    @Schema(description = "区县")
    @TableField("district")
    private String district;

    @Schema(description = "详细地址")
    @TableField("detail_address")
    private String detailAddress;

    @Schema(description = "邮政编码")
    @TableField("postal_code")
    private String postalCode;

    @Schema(description = "经度")
    @TableField("longitude")
    private BigDecimal longitude;

    @Schema(description = "纬度")
    @TableField("latitude")
    private BigDecimal latitude;

    @Schema(description = "是否默认地址：0-否，1-是")
    @TableField("is_default")
    private Integer isDefault;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
