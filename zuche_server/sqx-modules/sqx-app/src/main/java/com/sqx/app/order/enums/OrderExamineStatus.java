package com.sqx.app.order.enums;

/**
 * @author chengming
 * @since 2024/9/20
 */
public enum OrderExamineStatus {
    /**
     * 订单审核状态 1通过 2拒绝
     */
    PASS(1, "通过"),
    REFUSE(2, "拒绝")
    ;

    private final Integer code;
    private final String desc;

    OrderExamineStatus(Integer code, String desc) {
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
