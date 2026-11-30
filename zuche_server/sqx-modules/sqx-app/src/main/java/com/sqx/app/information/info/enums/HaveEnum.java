package com.sqx.app.information.info.enums;

/**
 * @author chengming
 * @since 2024/9/13
 */
public enum HaveEnum {
    /**
     * 1有 2无
     */
    HAVE(1, "有"),
    NOT_HAVE(2, "无")
    ;

    private final Integer code;
    private final String desc;

    HaveEnum(Integer code, String desc) {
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
