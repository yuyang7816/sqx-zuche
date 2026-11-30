package com.sqx.app.user.driver.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2026/3/10
 */
@Data
public class UserDriverInfoUpdateDefaultBo {

    @Schema(description = "ID")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "用户ID")
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @Schema(description = "是否默认：0-否，1-是")
    private Integer isDefault;
}
