package com.sqx.app.base.utils.wx;

import lombok.Data;

/**
 * 微信公众号 OAuth2 access_token 响应
 */
@Data
public class WxMpOAuthRes {

    private String accessToken;

    private Integer expiresIn;

    private String refreshToken;

    private String openid;

    private String scope;

    private String unionid;

    private Integer errcode;

    private String errmsg;
}
