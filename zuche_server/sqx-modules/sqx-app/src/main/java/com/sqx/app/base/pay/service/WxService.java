package com.sqx.app.base.pay.service;

import com.sqx.common.core.domain.Result;

import java.math.BigDecimal;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/4/1 10:33
 */
public interface WxService {

    Result payMoney(Long userId, BigDecimal money, Long parentId, Integer classify) throws Exception;

    Result payOrder(Long userId, Long orderId, Integer classify) throws Exception;

    Result payModifyOrder(Long userId, Long orderId, Integer classify) throws Exception;

    Result payRenewOrder(Long userId, Long orderId, Integer classify) throws Exception;

    Result payVipOrder(Long userId, Long vipId, Integer classify) throws Exception;

    String payBack(String resXml,Integer type);

    boolean refund(String ordersNo, BigDecimal refundMoney);

}
