package com.sqx.app.base.user.domain.entity;

import com.sqx.common.core.exception.BizException;

import java.util.Objects;

/**
 * @author chengming
 * @since 2025/8/20
 */
public enum OrderStatus {

    UNPAID(1, "待付款"),
    WAITING_FOR_SHIPMENT(2, "待取车"),
    SHIPPED(3, "进行中"),
    COMPLETED(4, "已完成"),
//    CLOSED(4, "已关闭"),
//    INVALID(5, "无效订单"),
//    REFUND_APPLY(6, "申请退款"),
    REFUNDED(7, "已取消"),
//    WAIT_COMPLETE(8, "待完成"),
//    CANCEL(9, "已取消"),
    COMMENT(10, "已评价"),
    ;

    private final Integer code;
    private final String desc;

    OrderStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static OrderStatus fromCode(Integer code) {
        for (OrderStatus orderStatus : values()) {
            if (orderStatus.getCode().equals(code)) {
                return orderStatus;
            }
        }

        throw new BizException("不支持的订单状态");
    }

    public static String getDescByCode(Integer code) {
        for (OrderStatus status : values()) {
            if (Objects.equals(status.getCode(), code)) {
                return status.getDesc();
            }
        }

        throw new IllegalArgumentException("错误的订单状态: " + code);
    }
}
