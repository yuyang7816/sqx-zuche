package com.sqx.app.coupon.user.enums;

/**
 * @author chengming
 * @since 2025/8/14
 */
public enum UserCouponStatus {
    /**
     * 优惠券状态 0正常  1已使用  2已失效
     */
    ENABLED(0, "正常"),
    USED(1, "已使用"),
    EXPIRED(2, "已失效"),
    ;

    private final Integer code;
    private final String desc;

    UserCouponStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
