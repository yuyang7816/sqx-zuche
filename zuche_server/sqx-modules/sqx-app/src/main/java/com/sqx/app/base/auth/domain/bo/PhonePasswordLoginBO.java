package com.sqx.app.base.auth.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/4/22
 */
@Data
public class PhonePasswordLoginBO {

    @Schema(description = "手机号")
    private String phoneNo;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "微信公众号 openId（H5 登录后绑定，可选）")
    private String mpOpenId;
}
