package com.sqx.app.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.base.utils.SenInfoCheckUtil;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.service.ICarInformationService;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.service.ICarOrderService;
import com.sqx.app.shop.db.service.ICarShopService;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.domain.CarShopIncomeDetail;
import com.sqx.app.shop.domain.bo.*;
import com.sqx.app.shop.domain.vo.CarShopInfoVo;
import com.sqx.app.shop.domain.vo.IndexDataVo;
import com.sqx.app.shop.domain.vo.ShopByModelGetVo;
import com.sqx.app.shop.domain.vo.ShopRevenueVo;
import com.sqx.app.shop.enums.ShopCalledEnum;
import com.sqx.app.shop.enums.ShopIncomeOptEnum;
import com.sqx.app.shop.enums.ShopStatus;
import com.sqx.app.shop.service.ICarShopIncomeDetailService;
import com.sqx.app.shop.service.ShopService;
import com.sqx.app.sysEvaluate.domain.entity.SysEvaluate;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.common.shiro.utils.UserContextHolder;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Service
public class ShopServiceImpl implements ShopService {
    @Resource
    private ICarShopService carShopService;
    @Resource
    private ICarShopIncomeDetailService shopIncomeDetailService;
    @Resource
    private ICarInformationService carInformationService;
    @Resource
    private ICarOrderService orderService;

    @Resource
    private UserMapper userMapper;

    @Resource
    private MessagesMapper messagesMapper;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private UserService userService;

    @Resource
    private UserWalletMapper userWalletMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result<Void> save(ShopSaveBo shopSaveBo) {
        CarShop carShop = new CarShop();
        BeanUtils.copyProperties(shopSaveBo, carShop);
        carShop.setStatus(ShopStatus.WAIT_EXAMINE.code());
        carShop.setCalled(ShopCalledEnum.support.code());
        carShop.setShopCommission(sysConfigDao.queryByKey("shop_rate").getParamValue());
        if (!carShopService.save(carShop)) {
            throw new SqxException("ERROR_50001"); // 商户信息保存失败
        }

        return Result.success();
    }

    @Override
    public Result<CarShopInfoVo> info(ShopInfoBo shopInfoBo) {
        CarShop carShop = carShopService.getById(shopInfoBo.getShopId());
        if (Objects.isNull(carShop)) {
            throw new SqxException("ERROR_50002"); // 商户信息不存在
        }

        CarShopInfoVo vo = new CarShopInfoVo();
        BeanUtils.copyProperties(carShop, vo);
        return Result.success(vo);
    }

    @Override
    public Result<IPage<CarShopInfoVo>> page(ShopPageBo shopPageBo) {
        Page<CarShop> initPage = PageUtil.initPage(shopPageBo.getPage(), shopPageBo.getLimit());

        QueryWrapper<CarShop> queryWrapper = new QueryWrapper<>();
        String shopName = shopPageBo.getShopName();
        String city = shopPageBo.getCity();
        queryWrapper.lambda()
                .and(StringUtils.isNotBlank(shopName), wrapper -> wrapper
                        .like(CarShop::getShopName, shopName)
                        .or()
                        .like(CarShop::getPhone, shopName)
                )
                .like(StringUtils.isNotBlank(shopPageBo.getUserName()), CarShop::getUserName, shopPageBo.getUserName())
                .eq(Objects.nonNull(shopPageBo.getStatus()), CarShop::getStatus, shopPageBo.getStatus())
                .and(StringUtils.isNotBlank(city), wrapper -> wrapper
                        .like(CarShop::getProvince, city)
                        .or()
                        .like(CarShop::getCity, city)
                        .or()
                        .like(CarShop::getDistrict, city));
        queryWrapper.lambda().orderByDesc(CarShop::getCreateTime);
        IPage<CarShop> carShopIPage = carShopService.page(initPage, queryWrapper);

        List<CarShopInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(carShopIPage.getRecords())) {
            for (CarShop carShop : carShopIPage.getRecords()) {
                CarShopInfoVo vo = new CarShopInfoVo();
                BeanUtils.copyProperties(carShop, vo);

                voList.add(vo);
            }
        }

        IPage<CarShopInfoVo> voIPage = PageUtil.copyPage(carShopIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<Void> update(ShopUpdateBo shopUpdateBo) {
        if (!checkShopExistById(shopUpdateBo.getId())) {
            throw new SqxException("ERROR_50002"); //商户信息不存在
        }

        UpdateWrapper<CarShop> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarShop::getId, shopUpdateBo.getId())
                .set(StringUtils.isNotBlank(shopUpdateBo.getShopName()), CarShop::getShopName, shopUpdateBo.getShopName())
                .set(StringUtils.isNotBlank(shopUpdateBo.getShopAddress()), CarShop::getShopAddress, shopUpdateBo.getShopAddress())
                .set(StringUtils.isNotBlank(shopUpdateBo.getUserName()), CarShop::getUserName, shopUpdateBo.getUserName())
                .set(Objects.nonNull(shopUpdateBo.getCapital()), CarShop::getCapital, shopUpdateBo.getCapital())
                .set(Objects.nonNull(shopUpdateBo.getRegistrationTime()), CarShop::getRegistrationTime, shopUpdateBo.getRegistrationTime())
                .set(StringUtils.isNotBlank(shopUpdateBo.getBusinessHours()), CarShop::getBusinessHours, shopUpdateBo.getBusinessHours())
                .set(StringUtils.isNotBlank(shopUpdateBo.getLicenseFront()), CarShop::getLicenseFront, shopUpdateBo.getLicenseFront())
                .set(StringUtils.isNotBlank(shopUpdateBo.getLicenseBack()), CarShop::getLicenseBack, shopUpdateBo.getLicenseBack())
                .set(StringUtils.isNotBlank(shopUpdateBo.getShopImg()), CarShop::getShopImg, shopUpdateBo.getShopImg())
                .set(StringUtils.isNotBlank(shopUpdateBo.getProvince()), CarShop::getProvince, shopUpdateBo.getProvince())
                .set(StringUtils.isNotBlank(shopUpdateBo.getCity()), CarShop::getCity, shopUpdateBo.getCity())
                .set(StringUtils.isNotBlank(shopUpdateBo.getDistrict()), CarShop::getDistrict, shopUpdateBo.getDistrict())
                .set(Objects.nonNull(shopUpdateBo.getLng()), CarShop::getLng, shopUpdateBo.getLng())
                .set(Objects.nonNull(shopUpdateBo.getLat()), CarShop::getLat, shopUpdateBo.getLat())
                .set(Objects.nonNull(shopUpdateBo.getCalled()), CarShop::getCalled, shopUpdateBo.getCalled())
                .set(StringUtils.isNotBlank(shopUpdateBo.getPhone()), CarShop::getPhone, shopUpdateBo.getPhone())
                .set(StringUtils.isNotBlank(shopUpdateBo.getContract()), CarShop::getContract, shopUpdateBo.getContract())
                .set(CarShop::getStatus, ShopStatus.WAIT_EXAMINE.code())
                .set(Objects.nonNull(shopUpdateBo.getIsBack()), CarShop::getIsBack, shopUpdateBo.getIsBack())
                .set(Objects.nonNull(shopUpdateBo.getIsTake()), CarShop::getIsTake, shopUpdateBo.getIsTake())
                .set(StringUtils.isNotBlank(shopUpdateBo.getTags()), CarShop::getTags, shopUpdateBo.getTags());

        if (!carShopService.update(new CarShop(), updateWrapper)) {
            throw new SqxException("更新商户信息失败"); // 更新商户信息失败
        }
        if (Objects.nonNull(shopUpdateBo.getIsTake())) {
            carInformationService.update(new LambdaUpdateWrapper<CarInformation>()
                    .eq(CarInformation::getShopId, shopUpdateBo.getId())
                    .set(CarInformation::getIsTake, shopUpdateBo.getIsTake()));
        }
        if (Objects.nonNull(shopUpdateBo.getIsBack())) {
            carInformationService.update(new LambdaUpdateWrapper<CarInformation>()
                    .eq(CarInformation::getShopId, shopUpdateBo.getId())
                    .set(CarInformation::getIsBack, shopUpdateBo.getIsBack()));
        }
        return Result.success();
    }


    @Override
    public Result<Void> updateAdmin(ShopUpdateBo shopUpdateBo) {
        if (!checkShopExistById(shopUpdateBo.getId())) {
            throw new SqxException("ERROR_50002"); //商户信息不存在
        }

        UpdateWrapper<CarShop> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarShop::getId, shopUpdateBo.getId())
                .set(StringUtils.isNotBlank(shopUpdateBo.getShopName()), CarShop::getShopName, shopUpdateBo.getShopName())
                .set(StringUtils.isNotBlank(shopUpdateBo.getShopAddress()), CarShop::getShopAddress, shopUpdateBo.getShopAddress())
                .set(StringUtils.isNotBlank(shopUpdateBo.getUserName()), CarShop::getUserName, shopUpdateBo.getUserName())
                .set(Objects.nonNull(shopUpdateBo.getCapital()), CarShop::getCapital, shopUpdateBo.getCapital())
                .set(Objects.nonNull(shopUpdateBo.getRegistrationTime()), CarShop::getRegistrationTime, shopUpdateBo.getRegistrationTime())
                .set(StringUtils.isNotBlank(shopUpdateBo.getBusinessHours()), CarShop::getBusinessHours, shopUpdateBo.getBusinessHours())
                .set(StringUtils.isNotBlank(shopUpdateBo.getLicenseFront()), CarShop::getLicenseFront, shopUpdateBo.getLicenseFront())
                .set(StringUtils.isNotBlank(shopUpdateBo.getLicenseBack()), CarShop::getLicenseBack, shopUpdateBo.getLicenseBack())
                .set(StringUtils.isNotBlank(shopUpdateBo.getShopImg()), CarShop::getShopImg, shopUpdateBo.getShopImg())
                .set(StringUtils.isNotBlank(shopUpdateBo.getProvince()), CarShop::getProvince, shopUpdateBo.getProvince())
                .set(StringUtils.isNotBlank(shopUpdateBo.getCity()), CarShop::getCity, shopUpdateBo.getCity())
                .set(StringUtils.isNotBlank(shopUpdateBo.getDistrict()), CarShop::getDistrict, shopUpdateBo.getDistrict())
                .set(Objects.nonNull(shopUpdateBo.getLng()), CarShop::getLng, shopUpdateBo.getLng())
                .set(Objects.nonNull(shopUpdateBo.getLat()), CarShop::getLat, shopUpdateBo.getLat())
                .set(Objects.nonNull(shopUpdateBo.getCalled()), CarShop::getCalled, shopUpdateBo.getCalled())
                .set(StringUtils.isNotBlank(shopUpdateBo.getPhone()), CarShop::getPhone, shopUpdateBo.getPhone())
                .set(StringUtils.isNotBlank(shopUpdateBo.getContract()), CarShop::getContract, shopUpdateBo.getContract())
                .set(StringUtils.isNotBlank(shopUpdateBo.getTags()), CarShop::getTags, shopUpdateBo.getTags())
                .set(Objects.nonNull(shopUpdateBo.getIsBack()), CarShop::getIsBack, shopUpdateBo.getIsBack())
                .set(Objects.nonNull(shopUpdateBo.getIsTake()), CarShop::getIsTake, shopUpdateBo.getIsTake())
                .set(StringUtils.isNotBlank(shopUpdateBo.getShopCommission()),CarShop::getShopCommission, shopUpdateBo.getShopCommission());

        if (!carShopService.update(new CarShop(), updateWrapper)) {
            throw new SqxException("更新商户信息失败"); // 更新商户信息失败
        }
        if (Objects.nonNull(shopUpdateBo.getIsTake())) {
            carInformationService.update(new LambdaUpdateWrapper<CarInformation>()
                    .eq(CarInformation::getShopId, shopUpdateBo.getId())
                    .set(CarInformation::getIsTake, shopUpdateBo.getIsTake()));
        }
        if (Objects.nonNull(shopUpdateBo.getIsBack())) {
            carInformationService.update(new LambdaUpdateWrapper<CarInformation>()
                    .eq(CarInformation::getShopId, shopUpdateBo.getId())
                    .set(CarInformation::getIsBack, shopUpdateBo.getIsBack()));
        }
        return Result.success();
    }

    @Override
    public Result<Void> delete(ShopInfoBo shopInfoBo) {
        if (!checkShopExistById(shopInfoBo.getShopId())) {
            throw new SqxException("商户信息不存在"); //商户信息不存在
        }

        if (!carShopService.removeById(shopInfoBo.getShopId())) {
            throw new SqxException("删除商户信息失败"); // 删除商户信息失败
        }

        return Result.success();
    }

    @Override
    public Result<Void> examine(ShopExamineBo shopExamineBo) {
        CarShop carShop = carShopService.getById(shopExamineBo.getShopId());
        if (Objects.isNull(carShop)) {
            throw new SqxException("商户信息不存在"); // 商户信息不存在
        }
        if (StringUtils.isNotBlank(shopExamineBo.getReason())) {
            carShop.setAuditDesc(shopExamineBo.getReason());
        }
        carShop.setStatus(shopExamineBo.getStatus());
        carShop.setUpdateTime(LocalDateTime.now());
        carShopService.updateById(carShop);
        if (Objects.nonNull(carShop.getIsTake())) {
            carInformationService.update(new LambdaUpdateWrapper<CarInformation>()
                    .eq(CarInformation::getShopId, carShop.getId())
                    .set(CarInformation::getIsTake, carShop.getIsTake()));
        }
        if (Objects.nonNull(carShop.getIsBack())) {
            carInformationService.update(new LambdaUpdateWrapper<CarInformation>()
                    .eq(CarInformation::getShopId, carShop.getId())
                    .set(CarInformation::getIsBack, carShop.getIsBack()));
        }
        UserEntity userEntity = userMapper.selectById(carShop.getUserId());
        if (Objects.nonNull(userEntity)) {
            if (shopExamineBo.getStatus() == 2){
                userEntity.setUserType(2);
                userMapper.updateById(userEntity);
            }
            Messages messageInfos = new Messages();
            messageInfos.setUserId(userEntity.getUserId());
            messageInfos.setUserName(userEntity.getUserName());
            messageInfos.setTitle("商户审核通知");
            messageInfos.setContent("您的商户审核结果为：" + (shopExamineBo.getStatus() == 2 ? "通过" : "拒绝"));
            messageInfos.setType(2);
            messageInfos.setIsRead(0);
            messageInfos.setCreateTime(LocalDateTime.now());
            messageInfos.setDataId(carShop.getId());
            messagesMapper.insert(messageInfos);
            if (userEntity.getMaOpenId() != null) {
                List<String> msgList = new ArrayList<>();
                msgList.add("商户审核通知");
                msgList.add("您的商户审核结果为：" + (shopExamineBo.getStatus() == 2 ? "通过" : "拒绝"));
                SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
                SenInfoCheckUtil.sendMsg(userEntity.getMaOpenId(), one.getParamValue(), msgList, 3);
            }
            if (userEntity.getClientid() != null) {
                userService.pushToSingle("商户审核通知", "您的商户审核结果为：" + (shopExamineBo.getStatus() == 2 ? "通过" : "拒绝"), userEntity.getClientid());
            }
        }
        return Result.success();
    }

    @Override
    public Result<IndexDataVo> indexData(IndexDataBo indexDataBo) {
        // 总收益
        BigDecimal totalRevenue = getShopTotalRevenue(indexDataBo.getShopId());

        // 总车辆
        Long totalCar = getShopTotalCarNum(indexDataBo.getShopId());

        // 订单量
        Long orderNum = getShopOrderNum(indexDataBo.getShopId());

        // 用户量
        Long userNum = getShopUserNum(indexDataBo.getShopId());

        IndexDataVo vo = new IndexDataVo();
        vo.setTotalRevenue(totalRevenue);
        vo.setTotalCar(totalCar);
        vo.setOrderNum(orderNum);
        vo.setUserNum(userNum);

        return Result.success(vo);
    }

    @Override
    public Result<ShopRevenueVo> revenue(ShopRevenueBo shopRevenueBo) {
        // 总收益
        BigDecimal totalRevenue = getShopTotalRevenue(shopRevenueBo.getShopId());

        // 本日收益
        BigDecimal todayRevenue = getShopTodayRevenue(shopRevenueBo.getShopId());

        // 本月收益
        BigDecimal monthRevenue = getShopMonthRevenue(shopRevenueBo.getShopId());

        // 本月提现
        BigDecimal monthWithdraw = getShopMonthWithdraw(shopRevenueBo.getShopId());

        ShopRevenueVo vo = new ShopRevenueVo();
        vo.setTotalRevenue(totalRevenue);
        vo.setTodayRevenue(todayRevenue);
        vo.setMonthRevenue(monthRevenue);
        vo.setMonthWithdraw(monthWithdraw);

        return Result.success(vo);
    }

    @Override
    public Result<CarShop> userShop() {
        CarShop carShop = carShopService.getOne(new LambdaQueryWrapper<CarShop>()
                .eq(CarShop::getUserId, UserContextHolder.getAppUserId())
        );
        if (carShop == null) {
            return Result.success();
        }
        UserWallet wallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, carShop.getUserId()));
        if (wallet != null) {
            carShop.setShopMoney(wallet.getShopAmount());
        } else {
            carShop.setShopMoney(BigDecimal.ZERO);
        }
        return Result.success(carShop);
    }

    @Override
    public List<ShopByModelGetVo> getByModelId(Long modelId,Integer isTake,Integer isBack) {
        List<ShopByModelGetVo> voList = carShopService.getByModelId(modelId,isTake,isBack);

        return voList;
    }

    @Override
    public Result<IPage<CarShopIncomeDetail>> incomePage(ShopIncomePageBo shopIncomePageBo) {
        if (shopIncomePageBo.getShopId() == null) {
            return Result.failed("店铺id不能为空");
        }
        CarShop carShop = carShopService.getById(shopIncomePageBo.getShopId());
        if (carShop == null) {
            return Result.failed("商户信息不存在");
        }
        if (!Objects.equals(carShop.getUserId(), shopIncomePageBo.getUserId())) {
            return Result.failed("无权查看该店铺收益明细");
        }
        Page<CarShopIncomeDetail> initPage = PageUtil.initPage(shopIncomePageBo.getPage(), shopIncomePageBo.getLimit());
        LambdaQueryWrapper<CarShopIncomeDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(CarShopIncomeDetail::getShopId, shopIncomePageBo.getShopId())
                .orderByDesc(CarShopIncomeDetail::getCreateTime);
        IPage<CarShopIncomeDetail> page = shopIncomeDetailService.page(initPage, queryWrapper);
        return Result.success(page);
    }

    /**
     * 店铺本日收益
     *
     * @param shopId
     * @return
     */
    private BigDecimal getShopTodayRevenue(Long shopId) {
        // 获取本日开始和结束时间
        LocalDateTime startTime = LocalDate.now().atTime(LocalTime.MIDNIGHT);
        LocalDateTime endTime = LocalDateTime.now();

        QueryWrapper<CarShopIncomeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .select("IFNULL(sum(amount), 0) as todayRevenue")
                .lambda()
                .eq(CarShopIncomeDetail::getShopId, shopId)
                .eq(CarShopIncomeDetail::getOpt, ShopIncomeOptEnum.INCR.code())
                .between(CarShopIncomeDetail::getCreateTime, startTime, endTime);

        Map<String, Object> amountMap = shopIncomeDetailService.getMap(queryWrapper);
        return (BigDecimal) amountMap.get("todayRevenue");
    }

    /**
     * 店铺本月提现
     *
     * @param shopId 店铺id
     * @return
     */
    private BigDecimal getShopMonthWithdraw(Long shopId) {
        // 获取本月开始和结束时间
        LocalDateTime startTime = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
        LocalDateTime endTime = LocalDateTime.now();

        QueryWrapper<CarShopIncomeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .select("IFNULL(sum(amount), 0) as monthWithdraw")
                .lambda()
                .eq(CarShopIncomeDetail::getShopId, shopId)
                .eq(CarShopIncomeDetail::getOpt, ShopIncomeOptEnum.DECR.code())
                .between(CarShopIncomeDetail::getCreateTime, startTime, endTime);

        Map<String, Object> amountMap = shopIncomeDetailService.getMap(queryWrapper);
        return (BigDecimal) amountMap.get("monthWithdraw");
    }

    /**
     * 店铺本月收益
     *
     * @param shopId 店铺id
     * @return
     */
    private BigDecimal getShopMonthRevenue(Long shopId) {
        // 获取本月开始和结束时间
        LocalDateTime startTime = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
        LocalDateTime endTime = LocalDateTime.now();

        QueryWrapper<CarShopIncomeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .select("IFNULL(sum(amount), 0) as monthRevenue")
                .lambda()
                .eq(CarShopIncomeDetail::getShopId, shopId)
                .eq(CarShopIncomeDetail::getOpt, ShopIncomeOptEnum.INCR.code())
                .between(CarShopIncomeDetail::getCreateTime, startTime, endTime);

        Map<String, Object> amountMap = shopIncomeDetailService.getMap(queryWrapper);
        return (BigDecimal) amountMap.get("monthRevenue");
    }

    /**
     * 店铺用户量
     *
     * @param shopId 店铺id
     * @return
     */
    private Long getShopUserNum(Long shopId) {
        QueryWrapper<CarOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .select(CarOrder::getUserId)
                .eq(CarOrder::getShopId, shopId);

        List<CarOrder> orderList = orderService.list(queryWrapper);

        return orderList.stream().map(CarOrder::getUserId).distinct().count();
    }

    /**
     * 店铺订单数量
     *
     * @param shopId 店铺id
     * @return
     */
    private Long getShopOrderNum(Long shopId) {
        QueryWrapper<CarOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarOrder::getShopId, shopId);

        return orderService.count(queryWrapper);
    }

    /**
     * 店铺车辆数量
     *
     * @param shopId 店铺id
     * @return
     */
    private Long getShopTotalCarNum(Long shopId) {
        QueryWrapper<CarInformation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarInformation::getShopId, shopId);

        return carInformationService.count(queryWrapper);
    }

    /**
     * 店铺总收益
     *
     * @param shopId 店铺id
     * @return
     */
    private BigDecimal getShopTotalRevenue(Long shopId) {
        QueryWrapper<CarShopIncomeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper
                .select("IFNULL(sum(amount), 0) as totalRevenue")
                .lambda()
                .eq(CarShopIncomeDetail::getShopId, shopId)
                .eq(CarShopIncomeDetail::getOpt, ShopIncomeOptEnum.INCR.code());

        Map<String, Object> amountMap = shopIncomeDetailService.getMap(queryWrapper);
        return (BigDecimal) amountMap.get("totalRevenue");
    }

    /**
     * 根据id查询商户信息是否存在
     *
     * @param id 商户id
     * @return boolean 商户信息是否存在
     */
    private boolean checkShopExistById(Long id) {
        QueryWrapper<CarShop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarShop::getId, id);

        return carShopService.exists(queryWrapper);
    }
}
