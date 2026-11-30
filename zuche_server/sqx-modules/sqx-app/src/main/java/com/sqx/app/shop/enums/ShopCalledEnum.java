package com.sqx.app.shop.enums;

/**
 * @author chengming
 * @since 2024/9/14
 */
public enum ShopCalledEnum {

    support(1, "支持"),
    nonsupport(2, "不支持"),
    ;

    private final Integer code;
    private final String desc;

    ShopCalledEnum(Integer code, String desc) {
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
