package com.sqx.app.user.driver.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 14:26:59
 */
@Data
public class UserDriverInfoInfoBo {

    @Schema(description = "主键ID")
    @NotNull(message = "id不能为空")
    private Long id;

}
