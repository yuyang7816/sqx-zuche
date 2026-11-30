package com.sqx.app.order.enums;

/**
 * @author chengming
 * @since 2024/9/14
 */
public enum OrderTypeEnum {
    /**
     * 订单类型 1租车订单 2延时订单
     */
    RENTAL(1, "租车订单"),
    DELAY(2, "延时订单")
    ;

    private final Integer code;
    private final String desc;

    OrderTypeEnum(Integer code, String desc) {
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
