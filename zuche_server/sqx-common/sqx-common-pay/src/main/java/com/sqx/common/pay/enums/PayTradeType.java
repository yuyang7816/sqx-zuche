package com.sqx.common.pay.enums;

/**
 * @author chengming
 * @since 2026/1/9
 */
public enum PayTradeType {

    // 微信小程序支付
    JSAPI("JSAPI"),
    // 扫码支付
    NATIVE("NATIVE"),
    // app 支付
    APP("APP"),
    // h5或微信公众号 支付
    H5("H5"),
    ;

    private final String code;

    PayTradeType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
