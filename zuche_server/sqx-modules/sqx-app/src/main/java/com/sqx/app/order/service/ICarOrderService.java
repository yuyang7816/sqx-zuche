package com.sqx.app.order.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.order.domain.bo.OrderInfoBo;
import com.sqx.app.order.domain.bo.OrderPageBo;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.vo.OrderInfoVo;

/**
* @author Administrator
* @description 针对表【car_order(订单)】的数据库操作Service
* @createDate 2024-09-14 14:42:10
*/
public interface ICarOrderService extends IService<CarOrder> {

    IPage<OrderInfoVo> getPage(Page<CarOrder> initPage, OrderPageBo orderPageBo);

    OrderInfoVo getInfo(OrderInfoBo orderInfoBo);

    void payOrder(String orderNo);

    void payModifyOrder(String orderNo);

    void payRenewOrder(String orderNo);

    IPage<OrderInfoVo> getPages(Page<CarOrder> initPage, OrderPageBo orderPageBo);
}
