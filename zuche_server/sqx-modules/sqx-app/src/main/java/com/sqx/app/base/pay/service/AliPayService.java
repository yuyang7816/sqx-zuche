package com.sqx.app.base.pay.service;

import com.sqx.common.core.domain.Result;

import java.math.BigDecimal;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/4/1 13:14
 */
public interface AliPayService {

    /**
     *
     * @param userId
     * @param money 支付金额
     * @param classify 4支付宝APP支付 5支付宝H5支付
     * @param parentId 关联id
     * @return
     */
    Result payMoney(Long userId, BigDecimal money,Long parentId, Integer classify);

    Result payOrder(Long userId, Long orderId, Integer classify);

    Result payModifyOrder(Long userId, Long orderId, Integer classify);

    Result payRenewOrder(Long userId, Long orderId, Integer classify);

    Result payVipOrder(Long userId, Long vipId, Integer classify);

    boolean aliRefund(String orderId, BigDecimal refundMoney);


}
