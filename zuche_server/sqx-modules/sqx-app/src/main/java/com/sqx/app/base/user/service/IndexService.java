package com.sqx.app.base.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.user.domain.bo.HistoryBO;
import com.sqx.app.base.user.domain.bo.LineStatisticsBO;
import com.sqx.app.base.user.domain.bo.StatisticsBo;
import com.sqx.app.base.user.domain.vo.*;

import java.util.List;

/**
 * @author chengming
 * @since 2026/1/9
 */
public interface IndexService {
    ShopProfitVO shopProfit(Long userId);

    UserIndexVO userIndex(Long userId);

    IndexStatisticsVo indexStatistics();

    OverviewStatisticsVo overviewStatistics();

    VehicleStatisticsVo vehicleStatistics();

    UserStatisticsVo userStatistics(StatisticsBo statisticsBo);

    OrderStatisticsVo orderStatistics(StatisticsBo statisticsBo);

    WithdrawStatisticsVo withdrawStatistics(StatisticsBo statisticsBo);

    PaymentStatisticsVo paymentStatistics(StatisticsBo statisticsBo);

    OrderLineVO orderLine(LineStatisticsBO lineStatisticsBO);

    UserLineVO userLine(LineStatisticsBO lineStatisticsBO);

    List<ShopStatisticsVO> shopStatistics(StatisticsBo statisticsBo);

    CouponStatisticsVO couponStatistics(StatisticsBo statisticsBo);
}
