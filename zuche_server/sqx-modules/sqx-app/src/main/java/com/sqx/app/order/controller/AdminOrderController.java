package com.sqx.app.order.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.order.domain.bo.*;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.PointRecords;
import com.sqx.app.order.domain.vo.OrderInfoVo;
import com.sqx.app.order.domain.vo.ShopOrderDataVo;
import com.sqx.app.order.service.OrderService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/9/14
 */
@Tag(name = "管理端-订单", description = "管理端-订单")
@RestController
@RequestMapping("admin/order")
public class AdminOrderController {
    @Resource
    private OrderService orderService;

    /**
     * 保存订单
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<CarOrder> save(@RequestBody OrderSaveBo orderSaveBo) {
        return orderService.save(orderSaveBo);
    }

    /**
     * 订单列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = OrderInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<OrderInfoVo>> page(@RequestBody OrderPageBo orderPageBo) {
        return orderService.page(orderPageBo);
    }

    /**
     * 订单详情
     */
    @Operation(summary = "订单详情")
    @ApiResponse(content = @Content(schema = @Schema(implementation = OrderInfoVo.class)))
    @PostMapping("info")
    public Result<OrderInfoVo> info(@RequestBody OrderInfoBo orderInfoBo) {
        return orderService.info(orderInfoBo);
    }

    /**
     * 发送租车合同
     */
    @Operation(summary = "发送租车合同")
    @PostMapping("sendRentalContract")
    public Result<Void> sendRentalContract(@RequestBody RentalContractSendBo rentalContractSendBo) {
        return orderService.sendRentalContract(rentalContractSendBo);
    }

    /**
     * 取消订单
     */
    @Operation(summary = "取消订单")
    @PostMapping("cancelOrder")
    public Result cancelOrder(@RequestBody CarOrder carOrder, Long userId) {
        return orderService.cancelOrder(carOrder, userId);
    }

    /**
     * 修改订单
     */
    @Operation(summary = "修改订单")
    @PostMapping("update")
    public Result update(@RequestBody OrderUpdateBo orderUpdateBo) {
        return orderService.update(orderUpdateBo);
    }

    /**
     * 订单续租
     */
    @Operation(summary = "订单续租")
    @PostMapping("delay")
    public Result<Void> delay(@RequestBody OrderUpdateBo orderUpdateBo) {
        return orderService.delay(orderUpdateBo);
    }

    /**
     * 审核订单
     */
    @Operation(summary = "审核订单")
    @PostMapping("examine")
    public Result<Void> examine(@RequestBody OrderExamineBo orderExamineBo) {
        return orderService.examine(orderExamineBo);
    }

    /**
     * 店铺订单量统计
     */
    @Operation(summary = "店铺订单量统计")
    @PostMapping("shopOrderData")
    public Result<ShopOrderDataVo> shopOrderData(@RequestBody ShopOrderDataBo shopOrderDataBo) {
        return orderService.shopOrderData(shopOrderDataBo);
    }


    /**
     * 店铺首页总收益、总车辆、订单量、剩余车辆统计
     */
    @Operation(summary = "店铺首页总收益、总车辆、订单量、剩余车辆统计")
    @PostMapping("shopHomeData")
    public Result shopHomeData(@RequestBody ShopOrderDataBo shopOrderDataBo) {
        return orderService.shopHomeData(shopOrderDataBo);
    }
    /**
     * 积分记录明细
     */
    @Operation(summary = "积分记录明细")
    @PostMapping("integralRecord")
    public Result integralRecord(@RequestBody PointRecords pointRecords) {
        IPage<PointRecords> voIPage = orderService.integralRecord(pointRecords,pointRecords.getUserId());
        return Result.success(voIPage);
    }
}
