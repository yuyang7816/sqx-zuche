package com.sqx.app.user.address.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 10:12:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserAddressPageBo extends PageParam {

    @Schema(description = "关联用户ID")
    private Long userId;

    @Schema(description = "姓名")
    private String receiverName;

    @Schema(description = "手机号")
    private String receiverPhone;

    @Schema(description = "省份编码")
    private String provinceCode;

    @Schema(description = "城市编码")
    private String cityCode;

    @Schema(description = "区县编码")
    private String districtCode;

    @Schema(description = "省份")
    @TableField("province")
    private String province;

    @Schema(description = "地址关键词（模糊匹配省、市、区、详细地址）")
    @TableField("city")
    private String city;

    @Schema(description = "区县")
    @TableField("district")
    private String district;

    @Schema(description = "邮政编码")
    private String postalCode;

    @Schema(description = "是否默认地址：0-否，1-是")
    private Integer isDefault;
}
