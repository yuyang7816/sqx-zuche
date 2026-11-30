package com.sqx.app.user.address.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2026/3/10
 */
@Data
public class UserAddressUpdateDefaultBo {

    @Schema(description = "地址ID")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "用户ID")
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "是否默认地址：0-否，1-是")
    private Integer isDefault;
}
