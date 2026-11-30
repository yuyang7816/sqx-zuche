package com.sqx.app.order.enums;

/**
 * @author chengming
 * @since 2024/9/14
 */
public enum OrderStatus {
    /**
     * 订单状态 1待支付 2待取车 3进行中 4已还车 5已逾期 6已延时 7已取消 8待审核 9审核未通过
     */
    WAIT_PAY(1, "待支付"),
    WAIT_PICKUP_CAR(2, "待取车"),
    TOWARD(3, "进行中"),
    RETURNED_CAR(4, "已还车"),
//    OVERDUE(5, "已逾期"),
//    DELAYED(6, "已延时"),
    CANCELED(7, "已取消"),
//    WAIT_AUDIT(8, "待审核"),
//    FAILED_AUDIT(9, "审核未通过"),
    COMMENT(10, "已评价"),
    ;

    private final Integer code;
    private final String desc;

    OrderStatus(Integer code, String desc) {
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
