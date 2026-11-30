package com.sqx.app.order.controller;

import com.alipay.api.domain.Shop;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.coupon.user.db.mapper.UserCouponMapper;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.order.domain.bo.*;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.ModifyLease;
import com.sqx.app.order.domain.entity.PointRecords;
import com.sqx.app.order.domain.entity.RenewInfo;
import com.sqx.app.order.domain.vo.OrderInfoVo;
import com.sqx.app.order.domain.vo.ShopOrderDataVo;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.order.mapper.ModifyLeaseMapper;
import com.sqx.app.order.mapper.RenewInfoMapper;
import com.sqx.app.order.service.ICarOrderService;
import com.sqx.app.order.service.OrderService;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.common.core.domain.Result;
import com.sqx.system.db.mapper.SysConfigDao;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/9/14
 */
@Tag(name = "用户端-订单", description = "用户端-订单")
@RestController
@RequestMapping("app/order")
public class AppOrderController {
    @Resource
    private OrderService orderService;

    @Resource
    private CarOrderMapper carOrderMapper;

    @Resource
    private CarShopMapper carShopMapper;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private RenewInfoMapper renewInfoMapper;

    @Resource
    private ModifyLeaseMapper modifyLeaseMapper;

    @Resource
    private ICarOrderService carOrderService;

    @Resource
    private UserCouponMapper userCouponMapper;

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
    @Login
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = OrderInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<OrderInfoVo>> page(@RequestAttribute Long userId, @RequestBody OrderPageBo orderPageBo) {
        orderPageBo.setUserId(userId);
        return orderService.page(orderPageBo);
    }

    /**
     * 商家查看订单列表
     */
    @Login
    @Operation(summary = "商家查看列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = OrderInfoVo.class)))
    @PostMapping("pages")
    public Result<IPage<OrderInfoVo>> pages(@RequestBody OrderPageBo orderPageBo) {
        return orderService.pages(orderPageBo);
    }

    /**
     * 订单详情
     */
    @Login
    @Operation(summary = "订单详情")
    @ApiResponse(content = @Content(schema = @Schema(implementation = OrderInfoVo.class)))
    @PostMapping("info")
    public Result<OrderInfoVo> info(@RequestAttribute Long userId, @RequestBody OrderInfoBo orderInfoBo) {
        orderInfoBo.setUserId(userId);
        return orderService.info(orderInfoBo);
    }

    /**
     * 发送租车合同用户添加邮箱
     */
    @Login
    @Operation(summary = "发送租车合同用户添加邮箱")
    @PostMapping("sendRentalContract")
    public Result<Void> sendRentalContract(@RequestBody RentalContractSendBo rentalContractSendBo, @RequestAttribute Long userId) {
        CarOrder carOrder = carOrderMapper.selectById(rentalContractSendBo.getOrderId());
        if (!carOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        return orderService.sendRentalContract(rentalContractSendBo);
    }

    /**
     * 修改订单的地址或租期
     */
    @Login
    @Operation(summary = "修改订单的地址或租期")
    @PostMapping("update")
    public Result update(@RequestAttribute Long userId, @RequestBody OrderUpdateBo orderUpdateBo) {
        CarOrder carOrder = carOrderMapper.selectById(orderUpdateBo.getOrderId());
        if (!carOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        orderUpdateBo.setUserId(userId);
        return orderService.update(orderUpdateBo);
    }

    /**
     * 订单续租
     */
    @Login
    @Operation(summary = "订单续租")
    @PostMapping("delay")
    public Result<Void> delay(@RequestAttribute Long userId, @RequestBody OrderUpdateBo orderUpdateBo) {
        CarOrder carOrder = carOrderMapper.selectById(orderUpdateBo.getOrderId());
        if (!carOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        orderUpdateBo.setUserId(userId);
        return orderService.delay(orderUpdateBo);
    }

    /**
     * 审核订单
     */
    @Login
    @Operation(summary = "审核订单")
    @PostMapping("examine")
    public Result<Void> examine(@RequestAttribute Long userId, @RequestBody OrderExamineBo orderExamineBo) {
        orderExamineBo.setUserId(userId);
        return orderService.examine(orderExamineBo);
    }

    /**
     * 商家提交违章金额
     */
    @Login
    @Operation(summary = "商家提交违章金额")
    @PostMapping("violation")
    public Result violation(@RequestBody OrderUpdateBo orderUpdateBo, @RequestAttribute Long userId) {
        CarShop shop = carShopMapper.selectById(orderUpdateBo.getShopId());
        if (Objects.isNull(shop)) {
            return Result.failed("商户不存在");
        }
        if (!Objects.equals(shop.getUserId(), userId)) {
            return Result.failed("商户信息异常");
        }
        return orderService.violation(orderUpdateBo, userId);
    }

    /**
     * 店铺订单量统计（待取、进行、取车、取消、续时、修改还车地点、修改取车地点、修改取还时间）
     */
    @Login
    @Operation(summary = "店铺订单量统计（待取、进行、取车、取消、续时、修改还车地点、修改取车地点、修改取还时间）")
    @PostMapping("shopOrderData")
    public Result<ShopOrderDataVo> shopOrderData(@RequestAttribute Long userId, @RequestBody ShopOrderDataBo shopOrderDataBo) {
        shopOrderDataBo.setUserId(userId);
        return orderService.shopOrderData(shopOrderDataBo);
    }

    /**
     * 店铺首页总收益、总车辆、订单量、剩余车辆统计
     */
    @Login
    @Operation(summary = "店铺首页总收益、总车辆、订单量、剩余车辆统计")
    @PostMapping("shopHomeData")
    public Result shopHomeData(@RequestAttribute Long userId, @RequestBody ShopOrderDataBo shopOrderDataBo) {
        shopOrderDataBo.setUserId(userId);
        return orderService.shopHomeData(shopOrderDataBo);
    }

    /**
     * 店铺获取累计收益、今日预估收益、本月预估收益、本月预估提现
     */
    @Login
    @Operation(summary = "店铺获取累计收益、今日预估收益、本月预估收益、本月预估提现")
    @PostMapping("shopRevenueData")
    public Result shopRevenueData(@RequestAttribute Long userId, @RequestBody ShopOrderDataBo shopRevenueDataBo) {
        shopRevenueDataBo.setUserId(userId);
        return orderService.shopRevenueData(shopRevenueDataBo);
    }

    /**
     * 用户获取可用资金、总资金、冻结资金
     */
    @Login
    @Operation(summary = "用户获取可用资金、总资金、冻结资金")
    @PostMapping("getPersonalFunds")
    public Result getPersonalFunds(@RequestAttribute Long userId) {
        return orderService.getPersonalFunds(userId);
    }

    /**
     * 余额支付订单
     */
    @Login
    @Operation(summary = "余额支付订单")
    @PostMapping("balancePay")
    public Result balancePay(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.balancePay(carOrder, userId);
    }

    /**
     * 余额支付修改订单
     */
    @Login
    @Operation(summary = "余额支付修改订单")
    @PostMapping("balancePayModify")
    public Result balancePayModify(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.balancePayModify(carOrder, userId);
    }

    /**
     * 余额支付续租订单
     */
    @Login
    @Operation(summary = "余额支付续租订单")
    @PostMapping("balanceContinuePay")
    public Result balanceContinuePay(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.balanceContinuePay(carOrder, userId);
    }

    /**
     * 用户确认取车
     */
    @Login
    @Operation(summary = "用户确认取车")
    @PostMapping("confirmPickup")
    public Result confirmPickup(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.confirmPickup(carOrder, userId);
    }

    /**
     * 用户确认还车
     */
    @Login
    @Operation(summary = "用户确认还车")
    @PostMapping("confirmReturn")
    public Result confirmReturn(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.confirmReturn(carOrder, userId);
    }

    /**
     * 商家上传合同
     */
    @Login
    @Operation(summary = "商家上传合同")
    @PostMapping("uploadContract")
    public Result uploadContract(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.uploadContract(carOrder, userId);
    }

    /**
     * 取消订单
     */
    @Login
    @Operation(summary = "取消订单")
    @PostMapping("cancelOrder")
    public Result cancelOrder(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.cancelOrder(carOrder, userId);
    }

    /**
     * 商家取消订单
     */
    @Login
    @Operation(summary = "商家取消订单")
    @PostMapping("shopCancelOrder")
    public Result shopCancelOrder(@RequestBody CarOrder carOrder, @RequestAttribute Long userId) {
        return orderService.shopCancelOrder(carOrder, userId);
    }

    /**
     * 积分记录明细
     */
    @Login
    @Operation(summary = "积分记录明细")
    @PostMapping("integralRecord")
    public Result integralRecord(@RequestBody PointRecords pointRecords, @RequestAttribute Long userId) {
        IPage<PointRecords> voIPage = orderService.integralRecord(pointRecords, userId);
        return Result.success(voIPage);
    }

    /**
     * 用户查询退款进度
     */
    @Login
    @Operation(summary = "用户查询退款进度")
    @PostMapping("refundInfo")
    public Result refundInfo(@RequestBody OrderInfoBo orderInfoBo, @RequestAttribute Long userId) {
        return orderService.refundInfo(orderInfoBo.getOrderId(), userId);
    }

    /**
     * 订单未支付取消订单
     */
    @Scheduled(cron = "0/6 * * * * ?")
    public void cancelOrder() {
        // 分钟
        String timeStr = sysConfigDao.queryByKey("cancel_order_time").getParamValue();
        if (StringUtils.isEmpty(timeStr)) {
            return;
        }
        long limitMinutes = Long.parseLong(timeStr);
        LocalDateTime thresholdTime = LocalDateTime.now().minusMinutes(limitMinutes);
        List<CarOrder> list = carOrderMapper.selectList(new LambdaQueryWrapper<CarOrder>()
                .eq(CarOrder::getOrderIsPay, 2)
                .lt(CarOrder::getCreateTime, thresholdTime));
        if (list == null || list.isEmpty()) {
            return;
        }
        List<Long> couponIds = list.stream().map(CarOrder::getCouponId).collect(Collectors.toList());
        userCouponMapper.update(null,new LambdaUpdateWrapper<UserCoupon>()
                .set(UserCoupon::getStatus, 0)
                .in(UserCoupon::getId, couponIds));
        for (CarOrder carOrder : list) {
            carOrder.setOrderStatus(7);
            carOrder.setUpdateTime(LocalDateTime.now());
            carOrderMapper.updateById(carOrder);
        }
    }

    /**
     * 已完成订单是否超过最晚提交违章信息时间
     */
    @Scheduled(cron = "0 * * * * ?")
    public void checkOrderIsOverdue() {
        // 如果订单已完成，设置最晚多久可以上传违章信息
        int lastDay = Integer.parseInt(sysConfigDao.queryByKey("upload_information").getParamValue());
        if (lastDay == 0) {
            return;
        }
        List<CarOrder> orderList = carOrderMapper.selectList(new LambdaQueryWrapper<CarOrder>()
                .eq(CarOrder::getOrderStatus, 4));
        if (orderList == null || orderList.isEmpty()) {
            return;
        }
        List<Long> orderIds = orderList.stream().map(CarOrder::getId).collect(Collectors.toList());
        List<RenewInfo> allRenews = renewInfoMapper.selectList(
                new LambdaQueryWrapper<RenewInfo>().in(RenewInfo::getOrderId, orderIds));
        Map<Long, RenewInfo> renewMap = new HashMap<>();
        for (RenewInfo renew : allRenews) {
            // 如果 Map 里没有，或者当前的比 Map 里已有的创建时间更晚，则放入
            RenewInfo existing = renewMap.get(renew.getOrderId());
            if (existing == null || renew.getCreateTime().isAfter(existing.getCreateTime())) {
                renewMap.put(renew.getOrderId(), renew);
            }
        }
        List<ModifyLease> allModifies = modifyLeaseMapper.selectList(
                new LambdaQueryWrapper<ModifyLease>().in(ModifyLease::getOrderId, orderIds));
        Map<Long, ModifyLease> modifyMap = new HashMap<>();
        for (ModifyLease modify : allModifies) {
            // 如果 Map 里没有，或者当前的比 Map 里已有的创建时间更晚，则放入
            ModifyLease existing = modifyMap.get(modify.getOrderId());
            if (existing == null || modify.getCreateTime().isAfter(existing.getCreateTime())) {
                modifyMap.put(modify.getOrderId(), modify);
            }
        }
        List<CarOrder> needUpdateList = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        for (CarOrder carOrder : orderList) {
            Long orderId = carOrder.getId();
            LocalDateTime finalBackTime = carOrder.getBackTime();
            RenewInfo renewInfo = renewMap.get(orderId);
            if (renewInfo != null) {
                finalBackTime = renewInfo.getBackTime();
            } else {
                ModifyLease modifyLease = modifyMap.get(orderId);
                if (modifyLease != null) {
                    finalBackTime = modifyLease.getLeaseBackTime();
                }
            }
            LocalDateTime thresholdTime = finalBackTime.plusDays(lastDay).withHour(23).withMinute(59).withSecond(59);
            if (now.isAfter(thresholdTime)) {
                carOrder.setOrderStatus(5);
                carOrder.setUpdateTime(LocalDateTime.now());
                needUpdateList.add(carOrder);
            }
        }
        if (!needUpdateList.isEmpty()) {
            carOrderService.updateBatchById(needUpdateList);
            System.out.println("定时任务：本次共有 " + needUpdateList.size() + " 张订单已超过最晚上传违章信息时间！");
        }
    }
}
