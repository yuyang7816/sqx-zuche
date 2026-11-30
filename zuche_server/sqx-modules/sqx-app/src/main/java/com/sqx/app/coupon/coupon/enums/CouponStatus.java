package com.sqx.app.coupon.coupon.enums;

/**
 * @author chengming
 * @since 2025/8/14
 */
public enum CouponStatus {
    /**
     * 状态：0=禁用，1=启用，-1=已过期
     */
    DISABLED(0, "禁用"),
    ENABLED(1, "启用"),
    EXPIRED(-1, "启用"),
    ;

    private final Integer code;
    private final String desc;

    CouponStatus(Integer code, String desc) {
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
