package com.sqx.app.base.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.user.domain.bo.HistoryBO;
import com.sqx.app.base.user.domain.bo.LineStatisticsBO;
import com.sqx.app.base.user.domain.bo.StatisticsBo;
import com.sqx.app.base.user.domain.vo.*;
import com.sqx.app.base.user.service.IndexService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2025/8/27
 */
@Tag(name = "管理端-统计", description = "管理端-统计")
@RestController
@RequestMapping("admin/index")
public class AdminIndexController {

    @Resource
    private IndexService indexService;

    @Operation(summary = "首页统计")
    @GetMapping("indexStatistics")
    public Result<IndexStatisticsVo> indexStatistics() {
        IndexStatisticsVo vo = indexService.indexStatistics();
        return Result.success(vo);
    }

    @Operation(summary = "经营数据总览")
    @GetMapping("overviewStatistics")
    public Result<OverviewStatisticsVo> overviewStatistics() {
        return Result.success(indexService.overviewStatistics());
    }

    @Operation(summary = "车辆状态分布")
    @GetMapping("vehicleStatistics")
    public Result<VehicleStatisticsVo> vehicleStatistics() {
        return Result.success(indexService.vehicleStatistics());
    }

    @Operation(summary = "用户分析")
    @PostMapping("userStatistics")
    public Result<UserStatisticsVo> userStatistics(@RequestBody @Validated StatisticsBo statisticsBo) {
        UserStatisticsVo vo = indexService.userStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "订单统计")
    @PostMapping("orderStatistics")
    public Result<OrderStatisticsVo> orderStatistics(@RequestBody StatisticsBo statisticsBo) {
        OrderStatisticsVo vo = indexService.orderStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "优惠券统计")
    @PostMapping("couponStatistics")
    public Result<CouponStatisticsVO> couponStatistics(@RequestBody StatisticsBo statisticsBo) {
        CouponStatisticsVO vo = indexService.couponStatistics(statisticsBo);
        return Result.success(vo);
    }


    @Operation(summary = "提现统计")
    @PostMapping("withdrawStatistics")
    public Result<WithdrawStatisticsVo> withdrawStatistics(@RequestBody StatisticsBo statisticsBo) {
        WithdrawStatisticsVo vo = indexService.withdrawStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(summary = "支付统计")
    @PostMapping("paymentStatistics")
    public Result<PaymentStatisticsVo> paymentStatistics(@RequestBody StatisticsBo statisticsBo) {
        PaymentStatisticsVo vo = indexService.paymentStatistics(statisticsBo);
        return Result.success(vo);
    }

    @Operation(description = "商户收益")
    @GetMapping("shopProfit")
    public Result<ShopProfitVO> shopProfit(Long userId) {
        ShopProfitVO vo = indexService.shopProfit(userId);
        return Result.success(vo);
    }

    @Operation(description = "用户首页统计")
    @GetMapping("userIndex")
    public Result<UserIndexVO> userIndex(@RequestParam("userId") Long userId) {
        UserIndexVO vo = indexService.userIndex(userId);
        return Result.success(vo);
    }

    @Operation(summary = "商户统计")
    @PostMapping("shopStatistics")
    public Result<List<ShopStatisticsVO>> shopStatistics(@RequestBody StatisticsBo statisticsBo) {
        List<ShopStatisticsVO> voList = indexService.shopStatistics(statisticsBo);
        return Result.success(voList);
    }



    @Operation(summary = "订单折线图")
    @PostMapping("orderLine")
    public Result<OrderLineVO> orderLine(@RequestBody LineStatisticsBO lineStatisticsBO) {
        OrderLineVO vo = indexService.orderLine(lineStatisticsBO);
        return Result.success(vo);
    }

    @Operation(summary = "用户增长折线图")
    @PostMapping("userLine")
    public Result<UserLineVO> userLine(@RequestBody LineStatisticsBO lineStatisticsBO) {
        UserLineVO vo = indexService.userLine(lineStatisticsBO);
        return Result.success(vo);
    }
}
