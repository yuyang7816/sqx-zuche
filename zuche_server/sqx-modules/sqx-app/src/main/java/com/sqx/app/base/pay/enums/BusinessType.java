package com.sqx.app.base.pay.enums;

import com.sqx.common.core.exception.BizException;

import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/21
 * 支付业务类型
 */
public enum BusinessType {
    order(1, "正常订单"),
    MODIFY_ORDER(2, "修改租期订单"),
    RENEW_ORDER(3, "续租订单"),
    VIP_ORDER(4, "会员订单"),
    RECHARGE(5, "充值订单");

    private final Integer code;
    private final String desc;

    BusinessType(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static BusinessType fromCode(Integer code) {
        for (BusinessType businessType :  BusinessType.values()) {
            if (Objects.equals(businessType.getCode(), code)) {
                return businessType;
            }
        }

        throw new BizException("不支持的业务类型");
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
