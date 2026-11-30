package com.sqx.app.base.auth.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BindMpOpenIdBo {

    @Schema(description = "微信公众号 openId")
    private String mpOpenId;
}
