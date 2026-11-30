package com.sqx.app.shop.enums;

/**
 * @author chengming
 * @since 2024/9/20
 */
public enum ShopIncomeOptEnum {
    /**
     * 店铺收益操作 1增加 2减少
     */
    INCR(1, "增加"),
    DECR(2, "减少"),
    ;

    private final Integer code;
    private final String desc;

    ShopIncomeOptEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer code() {
        return code;
    }

    public String desc() {
        return desc;
    }
}
