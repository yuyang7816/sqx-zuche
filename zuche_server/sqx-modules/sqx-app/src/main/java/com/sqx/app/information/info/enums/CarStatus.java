package com.sqx.app.information.info.enums;

/**
 * @author chengming
 * @since 2024/9/13
 */
public enum CarStatus {
    /**
     * 车辆状态 1空闲 2禁用 3租赁中
     */
    ENABLE(1, "空闲"),
    DISABLE(2, "禁用"),
    LEASE(3, "租赁中")
    ;

    private final Integer code;
    private final String desc;

    CarStatus(Integer code, String desc) {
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
