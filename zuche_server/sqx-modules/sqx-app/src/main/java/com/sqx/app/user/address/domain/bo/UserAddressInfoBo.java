package com.sqx.app.user.address.domain.bo;

import lombok.Data;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 10:12:21
 */
@Data
public class UserAddressInfoBo {

    @Schema(description = "主键ID")
    @NotNull(message = "id不能为空")
    private Long id;

}
