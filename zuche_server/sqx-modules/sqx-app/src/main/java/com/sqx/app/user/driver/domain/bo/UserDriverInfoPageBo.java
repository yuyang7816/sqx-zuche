package com.sqx.app.user.driver.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 14:26:59
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserDriverInfoPageBo extends PageParam {

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "身份证号")
    private String idCard;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "是否默认: 0-否, 1-是")
    private Integer isDefault;

}
