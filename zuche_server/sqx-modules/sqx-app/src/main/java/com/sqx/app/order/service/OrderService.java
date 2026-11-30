package com.sqx.app.order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.order.domain.bo.*;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.PointRecords;
import com.sqx.app.order.domain.vo.OrderInfoVo;
import com.sqx.app.order.domain.vo.ShopOrderDataVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/14
 */
public interface OrderService {
    Result<CarOrder> save(OrderSaveBo orderSaveBo);

    Result<IPage<OrderInfoVo>> page(OrderPageBo orderPageBo);

    Result<IPage<OrderInfoVo>> pages(OrderPageBo orderPageBo);

    Result<OrderInfoVo> info(OrderInfoBo orderInfoBo);

    Result<Void> sendRentalContract(RentalContractSendBo rentalContractSendBo);

    Result update(OrderUpdateBo orderUpdateBo);

    Result<Void> delay(OrderUpdateBo orderUpdateBo);

    Result<Void> examine(OrderExamineBo orderExamineBo);

    Result<ShopOrderDataVo> shopOrderData(ShopOrderDataBo shopOrderDataBo);

    Result balancePay(CarOrder carOrder,Long userId);

    Result balancePayModify(CarOrder carOrder, Long userId);

    Result cancelOrder(CarOrder carOrder, Long userId);

    Result confirmPickup(CarOrder carOrder, Long userId);

    Result confirmReturn(CarOrder carOrder, Long userId);

    IPage<PointRecords> integralRecord(PointRecords pointRecords, Long userId);

    Result uploadContract(CarOrder carOrder, Long userId);

    Result balanceContinuePay(CarOrder carOrder, Long userId);

    Result violation(OrderUpdateBo orderUpdateBo, Long userId);

    Result shopHomeData(ShopOrderDataBo shopOrderDataBo);

    Result shopRevenueData(ShopOrderDataBo shopRevenueDataBo);

    Result getPersonalFunds(Long userId);

    Result shopCancelOrder(CarOrder carOrder, Long userId);

    /**
     * 用户查询订单退款进度
     */
    Result refundInfo(Long orderId, Long userId);
}
