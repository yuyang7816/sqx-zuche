package com.sqx.app.coupon.coupon.enums;

/**
 * @author chengming
 * @since 2025/8/14
 */
public enum CouponIssueType {
    /**
     * 领取方式：0=直接领取，1=注册赠送，2=积分兑换，3=活动赠送，4=邀请奖励，5=会员专享
     */
    DIRECT(0, "直接领取"),
    SIGNUP_GIFT(1, "注册赠送"),
    POINTS_EXCHANGE(2, "积分兑换"),
    EVENT_GIFT(3, "活动赠送"),
    REFERRAL(4, "邀请奖励"),
    VIP_ONLY(5, "会员专享"),
    ;

    private final Integer code;
    private final String desc;

    CouponIssueType(Integer code, String desc) {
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
