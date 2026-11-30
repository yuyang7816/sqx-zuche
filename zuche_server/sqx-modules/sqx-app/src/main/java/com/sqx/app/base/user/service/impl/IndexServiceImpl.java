package com.sqx.app.base.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.user.db.service.IUserService;
import com.sqx.app.base.user.domain.bo.HistoryBO;
import com.sqx.app.base.user.domain.bo.LineStatisticsBO;
import com.sqx.app.base.user.domain.bo.StatisticsBo;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.domain.vo.*;
import com.sqx.app.base.user.service.IndexService;
import com.sqx.app.authentication.db.service.IUserAuthenticationService;
import com.sqx.app.authentication.domain.entity.UserAuthentication;
import com.sqx.app.coupon.user.db.service.IUserCouponService;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.enums.CarStatus;
import com.sqx.app.information.info.mapper.CarInformationMapper;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.enums.OrderStatus;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.referral.withdraw.db.service.IWithdrawRecordService;
import com.sqx.app.referral.withdraw.domain.entity.WithdrawRecord;
import com.sqx.app.shop.db.mapper.CarShopIncomeDetailMapper;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.enums.ShopStatus;
import com.sqx.app.sysComplaint.db.mapper.ComplaintMapper;
import com.sqx.app.sysComplaint.domain.entity.SysComplaint;
import com.sqx.app.utils.DateUtil;
import com.sqx.app.utils.StartAndEndTime;
import com.sqx.app.wallet.transaction.db.service.IUserWalletTransactionService;
import com.sqx.app.wallet.wallet.db.service.IUserWalletService;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.exception.BizException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2026/1/9
 */
@Service
public class IndexServiceImpl implements IndexService {

    @Resource
    private IUserWalletService iUserWalletService;
    @Resource
    private IUserWalletTransactionService iUserWalletTransactionService;
    @Resource
    private CarOrderMapper orderMapper;
    @Resource
    private IUserCouponService iUserCouponService;
    @Resource
    private IUserService iUserService;
    @Resource
    private IWithdrawRecordService iWithdrawRecordService;
    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Resource
    private CarShopMapper carShopMapper;

    @Resource
    private CarShopIncomeDetailMapper carShopIncomeDetailMapper;

    @Resource
    private CarInformationMapper carInformationMapper;

    @Resource
    private ComplaintMapper complaintMapper;

    @Resource
    private IUserAuthenticationService userAuthenticationService;

    @Override
    public ShopProfitVO shopProfit(Long userId) {
        UserWallet userWallet = iUserWalletService.getByUserId(userId);
        if (Objects.isNull(userWallet)) {
            throw new BizException("钱包信息不存在");
        }

        StartAndEndTime today = DateUtil.today();
        BigDecimal todayAmount = iUserWalletTransactionService.sumAmount(userId, today.getStartTime(), today.getEndTime());

        StartAndEndTime month = DateUtil.month();
        BigDecimal monthAmount = iUserWalletTransactionService.sumAmount(userId, month.getStartTime(), month.getEndTime());

        StartAndEndTime year = DateUtil.year();
        BigDecimal yearAmount = iUserWalletTransactionService.sumAmount(userId, year.getStartTime(), year.getEndTime());

        ShopProfitVO vo = new ShopProfitVO();
        vo.setCurrAmount(userWallet.getShopAmount());
        vo.setTodayAmount(todayAmount);
        vo.setMonthAmount(monthAmount);
        vo.setYearAmount(yearAmount);
        return vo;
    }

    @Override
    public UserIndexVO userIndex(Long userId) {
        UserWallet userWallet = iUserWalletService.getByUserId(userId);
        if (Objects.isNull(userWallet)) {
            throw new BizException("用户钱包不存在");
        }

        Long couponNum = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getUserId, userId)
                .eq(UserCoupon::getStatus, 0)
        );
//
//        Long voucherNum = voucherUserMapper.selectCount(new LambdaQueryWrapper<VoucherUser>()
//                .eq(VoucherUser::getUserId, userId)
//                .gt(VoucherUser::getAvailableNum, 0)
//                .eq(VoucherUser::getStatus, 1)
//        );
//
//        Long his = orderMapper.selectCount(new LambdaQueryWrapper<CarOrder>()
//                .eq(CarOrder::getUserId, userId)
//                .eq(CarOrder::getStatus, OrderStatus.COMPLETED.code())
//        );

        UserIndexVO vo = new UserIndexVO();
        vo.setAmount(userWallet.getAmount());
        vo.setCouponNum(couponNum);
//        vo.setVoucherNum(voucherNum);
//        vo.setHis(his);
        return vo;
    }

    @Override
    public IndexStatisticsVo indexStatistics() {
        StartAndEndTime today = DateUtil.today();
        StartAndEndTime month = DateUtil.month();
        StartAndEndTime year = DateUtil.year();

        // 总用户数
        Long userCount = iUserService.count();
        // 当天用户数
        Long todayUserCount = getUserCount(today.getStartTime(), today.getEndTime());
        // 当月用户数
        Long monthUserCount = getUserCount(month.getStartTime(), month.getEndTime());
        // 年用户数
        Long yearUserCount = getUserCount(year.getStartTime(), year.getEndTime());
        // 普通用户数
        Long normalUserCount = getUserTypeCount(1);
        // 会员用户数
        Long vipUserCount = getUserTypeCount(2);
        // 总订单数
        Long orderCount = getOrderCount(null);
        // 当天订单数
        Long dayOrderCount = getOrderCount(today);
        // 当月订单数
        Long monthOrderCount = getOrderCount(month);
        // 年订单数
        Long yearOrderCount = getOrderCount(year);
        // 总预估交易金额
        BigDecimal amount = getOrderAmount();
        // 当天预估交易金额
        BigDecimal dayAmount = getOrderAmount(today);
        // 当月预估交易金额
        BigDecimal monthAmount = getOrderAmount(month);
        // 年预估交易金额
        BigDecimal yearAmount = getOrderAmount(year);

        IndexStatisticsVo vo = new IndexStatisticsVo();
        vo.setUserCount(userCount);
        vo.setTodayUserCount(todayUserCount);
        vo.setMonthUserCount(monthUserCount);
        vo.setYearUserCount(yearUserCount);
        vo.setNormalUserCount(normalUserCount);
        vo.setWasteUserCount(vipUserCount);
        vo.setOrderCount(orderCount);
        vo.setDayOrderCount(dayOrderCount);
        vo.setMonthOrderCount(monthOrderCount);
        vo.setYearOrderCount(yearOrderCount);
        vo.setAmount(amount);
        vo.setDayAmount(dayAmount);
        vo.setMonthAmount(monthAmount);
        vo.setYearAmount(yearAmount);

        return vo;
    }

    @Override
    public OverviewStatisticsVo overviewStatistics() {
        StartAndEndTime today = DateUtil.today();
        StartAndEndTime month = DateUtil.month();

        Long userCount = iUserService.count();
        Long todayUserCount = getUserCount(today.getStartTime(), today.getEndTime());
        Long monthUserCount = getUserCount(month.getStartTime(), month.getEndTime());

        Long orderCount = getOrderCount(null);
        Long dayOrderCount = getOrderCount(today);
        Long monthOrderCount = getOrderCount(month);
        Long dayTowardCount = getOrderCountByStatus(today, OrderStatus.TOWARD.code());
        Long dayReturnedCount = getOrderCountByStatus(today, OrderStatus.RETURNED_CAR.code());

        BigDecimal amount = getOrderAmount();
        BigDecimal dayAmount = getOrderAmount(today);
        BigDecimal monthAmount = getOrderAmount(month);

        Long carIdleCount = countCarByStatus(CarStatus.ENABLE.code());
        Long carDisableCount = countCarByStatus(CarStatus.DISABLE.code());
        Long carLeaseCount = countCarByStatus(CarStatus.LEASE.code());
        Long carTotal = carIdleCount + carDisableCount + carLeaseCount;

        Long withdrawPendingCount = iWithdrawRecordService.count(new LambdaQueryWrapper<WithdrawRecord>()
                .eq(WithdrawRecord::getStatus, 1));
        Long shopPendingCount = carShopMapper.selectCount(new LambdaQueryWrapper<CarShop>()
                .eq(CarShop::getStatus, ShopStatus.WAIT_EXAMINE.code()));
        Long waitPickupCount = orderMapper.selectCount(new LambdaQueryWrapper<CarOrder>()
                .eq(CarOrder::getOrderStatus, OrderStatus.WAIT_PICKUP_CAR.code()));
        Long complaintPendingCount = complaintMapper.selectCount(new LambdaQueryWrapper<SysComplaint>()
                .in(SysComplaint::getComplaintState, Arrays.asList(2, 5)));
        Long authPendingCount = userAuthenticationService.count(new LambdaQueryWrapper<UserAuthentication>()
                .eq(UserAuthentication::getStatus, 1));

        OverviewStatisticsVo vo = new OverviewStatisticsVo();
        vo.setUserCount(userCount);
        vo.setTodayUserCount(todayUserCount);
        vo.setMonthUserCount(monthUserCount);
        vo.setOrderCount(orderCount);
        vo.setDayOrderCount(dayOrderCount);
        vo.setMonthOrderCount(monthOrderCount);
        vo.setDayTowardCount(dayTowardCount);
        vo.setDayReturnedCount(dayReturnedCount);
        vo.setAmount(amount);
        vo.setDayAmount(dayAmount);
        vo.setMonthAmount(monthAmount);
        vo.setCarTotal(carTotal);
        vo.setCarIdleCount(carIdleCount);
        vo.setCarLeaseCount(carLeaseCount);
        vo.setCarDisableCount(carDisableCount);
        vo.setWithdrawPendingCount(withdrawPendingCount);
        vo.setShopPendingCount(shopPendingCount);
        vo.setWaitPickupCount(waitPickupCount);
        vo.setComplaintPendingCount(complaintPendingCount);
        vo.setAuthPendingCount(authPendingCount);
        vo.setTodoTotal(withdrawPendingCount + shopPendingCount + waitPickupCount + complaintPendingCount + authPendingCount);
        return vo;
    }

    @Override
    public VehicleStatisticsVo vehicleStatistics() {
        Long idle = countCarByStatus(CarStatus.ENABLE.code());
        Long disable = countCarByStatus(CarStatus.DISABLE.code());
        Long lease = countCarByStatus(CarStatus.LEASE.code());

        VehicleStatisticsVo vo = new VehicleStatisticsVo();
        vo.setTotal(idle + disable + lease);
        List<VehicleStatisticsVo.Item> list = new ArrayList<>();
        list.add(new VehicleStatisticsVo.Item(CarStatus.ENABLE.desc(), idle));
        list.add(new VehicleStatisticsVo.Item(CarStatus.LEASE.desc(), lease));
        list.add(new VehicleStatisticsVo.Item(CarStatus.DISABLE.desc(), disable));
        vo.setList(list);
        return vo;
    }

    @Override
    public UserStatisticsVo userStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        Long userCount = iUserService.count(new LambdaQueryWrapper<UserEntity>()
                .between(UserEntity::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );
        Long normalUserCount = getUserCountByType(statisticsBo.getStartTime(), statisticsBo.getEndTime(), 1);
        Long wasteUserCount = getUserCountByType(statisticsBo.getStartTime(), statisticsBo.getEndTime(), 2);
//        Long vipUserCount = getVipUserCount(statisticsBo.getStartTime(), statisticsBo.getEndTime());
        UserStatisticsVo vo = new UserStatisticsVo();
        vo.setUserCount(userCount);
        vo.setNormalUserCount(normalUserCount);
        vo.setWasteUserCount(wasteUserCount);
//        vo.setVipUserCount(vipUserCount);
        return vo;
    }

    private Long getVipUserCount(LocalDateTime startTime, LocalDateTime endTime) {
        if (Objects.isNull(startTime) && Objects.isNull(endTime)) {
            return iUserService.count(new LambdaQueryWrapper<UserEntity>()
                    .eq(UserEntity::getIsVip, 1));
        }
        if (Objects.nonNull(startTime) && Objects.nonNull(endTime)) {
            return iUserService.count(new LambdaQueryWrapper<UserEntity>()
                    .eq(UserEntity::getIsVip, 1)
                    .between(UserEntity::getVipEndTime, startTime, endTime));
        }
        return 0L;
    }

    @Override
    public OrderStatisticsVo orderStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        LambdaQueryWrapper<CarOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(CarOrder::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime());
        List<CarOrder> orders = orderMapper.selectList(queryWrapper);
        Map<Integer, Long> map = orders.stream().collect(Collectors.groupingBy(CarOrder::getOrderStatus, Collectors.counting()));

        List<OrderStatisticsVo.OrderStatistics> orderStatisticsList = new ArrayList<>();
        for (OrderStatus orderStatus : OrderStatus.values()) {
            OrderStatisticsVo.OrderStatistics orderStatistics = new OrderStatisticsVo.OrderStatistics();
            orderStatistics.setStatus(orderStatus.code());
            orderStatistics.setDesc(orderStatus.desc());
            orderStatistics.setCount(map.getOrDefault(orderStatus.code(), 0L));

            orderStatisticsList.add(orderStatistics);
        }

        OrderStatisticsVo vo = new OrderStatisticsVo();
        vo.setTotalCount((long) orders.size());
        vo.setOrderStatisticsList(orderStatisticsList);

        return vo;
    }

    @Override
    public WithdrawStatisticsVo withdrawStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        LambdaQueryWrapper<WithdrawRecord> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(Objects.nonNull(statisticsBo.getType()), WithdrawRecord::getType, statisticsBo.getType())
                .between(WithdrawRecord::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime());

        List<WithdrawRecord> withdrawRecordList = iWithdrawRecordService.list(queryWrapper);
        BigDecimal totalAmount = withdrawRecordList.stream().map(WithdrawRecord::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
        Long totalCount = (long) withdrawRecordList.size();
        Long waitCount = withdrawRecordList.stream().filter(item -> Objects.equals(1, item.getStatus())).count();

        WithdrawStatisticsVo vo = new WithdrawStatisticsVo();
        vo.setTotalAmount(totalAmount);
        vo.setTotalCount(totalCount);
        vo.setWaitCount(waitCount);
        return vo;
    }

    @Override
    public PaymentStatisticsVo paymentStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        BigDecimal totalAmount = payDetailsMapper.sumAmount(null, statisticsBo.getStartTime(), statisticsBo.getEndTime());

        PaymentStatisticsVo vo = new PaymentStatisticsVo();
        vo.setTotalAmount(totalAmount);
        List<Map<String, Object>> platformStats = payDetailsMapper.sumAmount1(
                statisticsBo.getStartTime(),
                statisticsBo.getEndTime()
        );
        List<PaymentStatisticsVo.DataInfo> dataInfos = new ArrayList<>();
        if (platformStats != null) {
            for (Map<String, Object> map : platformStats) {
                String platform = (String) map.get("platform");
                BigDecimal amount = (BigDecimal) map.get("amount");
                dataInfos.add(new PaymentStatisticsVo.DataInfo(platform, amount));
            }
        }
        vo.setDataInfoList(dataInfos);
        return vo;
    }

    private List<CarOrder> listOrder(LocalDateTime startTime, LocalDateTime endTime) {
        return orderMapper.selectList(new LambdaQueryWrapper<CarOrder>()
                .between(CarOrder::getCreateTime, startTime, endTime)
        );
    }

    @Override
    public OrderLineVO orderLine(LineStatisticsBO lineStatisticsBO) {
        List<CarOrder> orders = listOrder(lineStatisticsBO.getStartTime().atStartOfDay(), lineStatisticsBO.getEndTime().atTime(LocalTime.MAX));
        List<LocalDate> rangeDates = DateUtil.dateRange(lineStatisticsBO.getStartTime(), lineStatisticsBO.getEndTime());

        Map<LocalDate, Map<Integer, Long>> statMap = orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCreateTime().toLocalDate(),
                        Collectors.groupingBy(
                                CarOrder::getOrderStatus,
                                Collectors.counting()
                        )
                ));

        OrderLineVO vo = new OrderLineVO();
        List<String> xdates = new ArrayList<>();
        List<Long> totals = new ArrayList<>();
        List<BigDecimal> amounts = new ArrayList<>();
        List<Long> unpaidCounts = new ArrayList<>();            // 1: 待付款
        List<Long> waitingShipmentCounts = new ArrayList<>();   // 2: 待取车
        List<Long> shippedCounts = new ArrayList<>();           // 3: 进行中
        List<Long> completedCounts = new ArrayList<>();         // 4: 已完成
        List<Long> invalidCounts = new ArrayList<>();           // 7: 已取消
        List<Long> commentedCounts = new ArrayList<>();         // 10: 已评价

        Map<LocalDate, List<CarOrder>> ordersByDate = orders.stream()
                .collect(Collectors.groupingBy(order -> order.getCreateTime().toLocalDate()));

        for (LocalDate date : rangeDates) {
            xdates.add(date.toString());

            Map<Integer, Long> statusCounts = statMap.getOrDefault(date, new HashMap<>());

            long unpaid = statusCounts.getOrDefault(1, 0L);
            long waitingForShipment = statusCounts.getOrDefault(2, 0L);
            long shipped = statusCounts.getOrDefault(3, 0L);
            long completed = statusCounts.getOrDefault(4, 0L);
            long cancelled = statusCounts.getOrDefault(7, 0L);
            long commented = ordersByDate.getOrDefault(date, Collections.emptyList()).stream()
                    .filter(order -> Objects.equals(order.getIsComment(), 1))
                    .count();

            long total = unpaid + waitingForShipment + shipped + completed + cancelled;

            BigDecimal dayAmount = ordersByDate.getOrDefault(date, Collections.emptyList()).stream()
                    .filter(order -> order.getOrderStatus() != null
                            && (order.getOrderStatus() == 2 || order.getOrderStatus() == 3 || order.getOrderStatus() == 4))
                    .map(this::calcOrderAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            totals.add(total);
            amounts.add(dayAmount);
            unpaidCounts.add(unpaid);
            waitingShipmentCounts.add(waitingForShipment);
            shippedCounts.add(shipped);
            completedCounts.add(completed);
            invalidCounts.add(cancelled);
            commentedCounts.add(commented);
        }
        //日期
        vo.setXDates(xdates);
        // 总订单数
        vo.setTotals(totals);
        vo.setAmounts(amounts);
        // 待付款
        vo.setUnpaidCounts(unpaidCounts);
        // 待取车
        vo.setWaitingForShipmentCounts(waitingShipmentCounts);
        // 进行中
        vo.setShippedCounts(shippedCounts);
        // 已完成
        vo.setCompletedCounts(completedCounts);
        // 已取消订单
        vo.setInvalidCounts(invalidCounts);
        // 已评价订单
        vo.setCommentCounts(commentedCounts);

        return vo;
    }

    @Override
    public UserLineVO userLine(LineStatisticsBO lineStatisticsBO) {
        List<LocalDate> dateRanges = DateUtil.dateRange(lineStatisticsBO.getStartTime(), lineStatisticsBO.getEndTime());

        List<Map<String, Object>> maps = iUserService.getBaseMapper().selectMaps(new QueryWrapper<UserEntity>()
                .select("DATE_FORMAT(create_time, '%Y-%m-%d') as dayStr", "COUNT(*) as cnt")
                .ge("create_time", lineStatisticsBO.getStartTime().atStartOfDay())
                .le("create_time", lineStatisticsBO.getEndTime().atTime(LocalTime.MAX))
                .groupBy("DATE_FORMAT(create_time, '%Y-%m-%d')")
                .orderByAsc("dayStr")
        );

        List<UserLineVO.UserLine> userLines = maps.stream().map(map -> {
            UserLineVO.UserLine dto = new UserLineVO.UserLine();
            dto.setDayStr((String) map.get("dayStr"));
            dto.setCnt(Math.toIntExact((Long) map.get("cnt")));
            return dto;
        }).collect(Collectors.toList());

        Map<String, Integer> userLineMap = userLines.stream()
                .collect(Collectors.toMap(
                        UserLineVO.UserLine::getDayStr,
                        UserLineVO.UserLine::getCnt
                ));

        List<String> xdates = new ArrayList<>();
        List<Integer> seriesData = new ArrayList<>();
        for (LocalDate date : dateRanges) {
            xdates.add(date.toString());
            seriesData.add(userLineMap.getOrDefault(date.toString(), 0));
        }

        UserLineVO vo = new UserLineVO();
        vo.setXDate(xdates);
        vo.setSeries(seriesData);
        return vo;
    }

    @Override
    public List<ShopStatisticsVO> shopStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        List<CarShop> shops = carShopMapper.selectList(new LambdaQueryWrapper<CarShop>()
                .between(CarShop::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime()));

        List<ShopStatisticsVO> voList = new ArrayList<>();
        for (CarShop shop : shops) {
            ShopStatisticsVO vo = new ShopStatisticsVO();
            vo.setShopName(shop.getShopName());
            vo.setShopAddress(shop.getProvince() + shop.getCity() + shop.getDistrict());
            vo.setStatus(shop.getStatus());

            BigDecimal shopBalance = carShopIncomeDetailMapper.getByShopId(shop.getId());
            if (shopBalance != null) {
                vo.setAmount(shopBalance);
            }
            voList.add(vo);
        }

        return voList;
    }

    @Override
    public CouponStatisticsVO couponStatistics(StatisticsBo statisticsBo) {
        statisticsBo.initFormattedDateRange();

        // 已领取优惠券数量
        long totalCount = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .between(UserCoupon::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        // 已使用优惠券数量
        long usedCount = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getStatus, 1)
                .between(UserCoupon::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        // 失效优惠券数量
        long expireCount = iUserCouponService.count(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getStatus, 2)
                .between(UserCoupon::getCreateTime, statisticsBo.getStartTime(), statisticsBo.getEndTime())
        );

        // 已领取优惠券金额
        BigDecimal totalAmount = iUserCouponService.sumAmount(null, statisticsBo.getStartTime(), statisticsBo.getEndTime());
        // 已使用优惠券金额
        BigDecimal usedAmount = iUserCouponService.sumAmount(1, statisticsBo.getStartTime(), statisticsBo.getEndTime());
        // 失效优惠券金额
        BigDecimal expireAmount = iUserCouponService.sumAmount(2, statisticsBo.getStartTime(), statisticsBo.getEndTime());

        CouponStatisticsVO vo = new CouponStatisticsVO();
        vo.setTotalCount(totalCount);
        vo.setUsedCount(usedCount);
        vo.setExpireCount(expireCount);
        vo.setTotalAmount(totalAmount);
        vo.setUsedAmount(usedAmount);
        vo.setExpireAmount(expireAmount);

        return vo;
    }

    private Long getUserCountByType(LocalDateTime startTime, LocalDateTime endTime, Integer type) {
        if (Objects.isNull(startTime) && Objects.isNull(endTime)) {
            return iUserService.count();
        }

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(UserEntity::getUserType, type)
                .between(UserEntity::getCreateTime, startTime, endTime);

        return iUserService.count(queryWrapper);
    }

    private Long getUserTypeCount(Integer userType) {
        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserEntity::getUserType, userType);

        return iUserService.count(queryWrapper);
    }

    private Long getUserCount(LocalDateTime startTime, LocalDateTime endTime) {
        if (Objects.isNull(startTime) && Objects.isNull(endTime)) {
            return iUserService.count();
        }

        LambdaQueryWrapper<UserEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(UserEntity::getCreateTime, startTime, endTime);

        return iUserService.count(queryWrapper);
    }


    private BigDecimal getOrderAmount(StartAndEndTime startAndEndTime) {
        return orderMapper.sumAmount(startAndEndTime.getStartTime(), startAndEndTime.getEndTime());
    }


    private BigDecimal getOrderAmount() {
        return orderMapper.sumAmount(null, null);
    }

    private Long getOrderCount(StartAndEndTime startAndEndTime) {
        if (Objects.isNull(startAndEndTime)) {
            return orderMapper.selectCount(new LambdaQueryWrapper<CarOrder>()
                    .ne(CarOrder::getOrderStatus, 1));
        }

        LambdaQueryWrapper<CarOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.between(CarOrder::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());

        return orderMapper.selectCount(queryWrapper);
    }

    private Long getOrderCountByStatus(StartAndEndTime startAndEndTime, Integer status) {
        LambdaQueryWrapper<CarOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CarOrder::getOrderStatus, status);
        if (Objects.nonNull(startAndEndTime)) {
            queryWrapper.between(CarOrder::getCreateTime, startAndEndTime.getStartTime(), startAndEndTime.getEndTime());
        }
        return orderMapper.selectCount(queryWrapper);
    }

    private Long countCarByStatus(Integer status) {
        return carInformationMapper.selectCount(new LambdaQueryWrapper<CarInformation>()
                .eq(CarInformation::getStatus, status));
    }

    private BigDecimal calcOrderAmount(CarOrder order) {
        BigDecimal actual = order.getActualPrice() == null ? BigDecimal.ZERO : order.getActualPrice();
        BigDecimal fine = order.getFineAmount() == null ? BigDecimal.ZERO : order.getFineAmount();
        BigDecimal deduct = order.getDeductDeposit() == null ? BigDecimal.ZERO : order.getDeductDeposit();
        return actual.add(fine).add(deduct);
    }
}
