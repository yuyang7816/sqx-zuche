package com.sqx.app.shop.enums;

/**
 * @author chengming
 * @since 2024/9/11
 */
public enum ShopStatus {
    /**
     * 商户状态 1待审核 2正常 3已拒绝 4禁用
     */
    WAIT_EXAMINE(1, "待审核"),
    ENABLE(2, "正常"),
    REFUSE(3, "已拒绝"),
    DISABLE(4, "禁用")
    ;

    private final Integer code;
    private final String desc;

    ShopStatus(Integer code, String desc) {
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
