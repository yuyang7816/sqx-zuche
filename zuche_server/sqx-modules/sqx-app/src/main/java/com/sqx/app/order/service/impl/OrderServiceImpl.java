package com.sqx.app.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.pay.service.AliPayService;
import com.sqx.app.base.pay.service.WxService;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.db.mapper.UserMoneyDetailsMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.domain.entity.UserMoneyDetails;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.base.utils.SenInfoCheckUtil;
import com.sqx.app.cashOut.db.mapper.CashOutMapper;
import com.sqx.app.coupon.coupon.db.service.ICouponService;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.user.db.mapper.UserCouponMapper;
import com.sqx.app.coupon.user.db.service.IUserCouponService;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.coupon.user.enums.UserCouponStatus;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.app.information.info.service.ICarInformationService;
import com.sqx.app.order.domain.bo.*;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.ModifyLease;
import com.sqx.app.order.domain.entity.PointRecords;
import com.sqx.app.order.domain.entity.RenewInfo;
import com.sqx.app.order.domain.vo.OrderInfoVo;
import com.sqx.app.order.domain.vo.ShopOrderDataVo;
import com.sqx.app.order.enums.OrderExamineStatus;
import com.sqx.app.order.enums.OrderStatus;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.order.mapper.ModifyLeaseMapper;
import com.sqx.app.order.mapper.PointRecordsMapper;
import com.sqx.app.order.mapper.RenewInfoMapper;
import com.sqx.app.order.service.ICarOrderService;
import com.sqx.app.order.service.OrderService;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.shop.db.mapper.CarShopIncomeDetailMapper;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.db.service.ICarShopService;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.domain.CarShopIncomeDetail;
import com.sqx.app.verifySheet.db.mapper.CarVerifySheetMapper;
import com.sqx.app.verifySheet.domain.CarVerifySheet;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.common.mail.service.IMailService;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2024/9/14
 */
@Slf4j
@Service
public class OrderServiceImpl implements OrderService {
    @Resource
    private ICarOrderService orderService;
    @Resource
    private CarOrderMapper carOrderMapper;
    @Resource
    private ICouponService iCouponService;
    @Resource
    private IUserCouponService iUserCouponService;
    @Resource
    private ICarInformationService carInformationService;
    @Resource
    private UserService userService;

    @Resource
    private UserMapper userMapper;
    @Resource
    private IMailService iMailService;
    @Resource
    private ICarShopService shopService;

    @Resource
    private UserWalletMapper userWalletMapper;

    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private CarVerifySheetMapper carVerifySheetMapper;

    @Resource
    private UserWalletTransactionMapper userWalletTransactionMapper;

    @Resource
    private PointRecordsMapper pointRecordsMapper;

    @Resource
    private CarShopMapper carShopMapper;

    @Resource
    private RenewInfoMapper renewInfoMapper;

    @Resource
    private ModifyLeaseMapper modifyLeaseMapper;

    @Resource
    private MessagesMapper messagesMapper;

    @Resource
    private WxService wxService;

    @Resource
    private AliPayService aliPayService;

    @Resource
    private UserCouponMapper userCouponMapper;

    @Resource
    private CashOutMapper cashOutMapper;

    @Resource
    private CarShopIncomeDetailMapper carShopIncomeDetailMapper;

    @Resource
    private UserMoneyDetailsMapper userMoneyDetailsMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result<CarOrder> save(OrderSaveBo orderSaveBo) {
        if (orderSaveBo.getCarInfoId() != null) {
            CarInformation carInformation = carInformationService.getById(orderSaveBo.getCarInfoId());
            if (carInformation != null && carInformation.getStatus() != 1) {
                return Result.failed("该车辆已被租赁，请选择其他车辆");
            }
        }
        CarOrder carOrder = new CarOrder();
        BeanUtils.copyProperties(orderSaveBo, carOrder);
        carOrder.setOrderNo(GenUtil.genOrderNo());
        carOrder.setOrderStatus(OrderStatus.WAIT_PAY.code());

        // 处理优惠券
        if (Objects.nonNull(carOrder.getCouponId())) {
            OrderServiceImpl currentProxy = (OrderServiceImpl) AopContext.currentProxy();
            currentProxy.couponHandler(carOrder.getCouponId(), orderSaveBo.getUserId(), orderSaveBo.getLeasePrice());
            UserCoupon userCoupon = iUserCouponService.getById(carOrder.getCouponId());
            BigDecimal couponAmount = userCoupon.getAmount();
            if (couponAmount == null && userCoupon.getCouponId() != null) {
                Coupon coupon = iCouponService.getById(userCoupon.getCouponId());
                couponAmount = coupon != null ? coupon.getAmount() : BigDecimal.ZERO;
            }
            if (couponAmount == null) {
                couponAmount = BigDecimal.ZERO;
            }
            carOrder.setCouponMoney(couponAmount);
            carOrder.setPrice(orderSaveBo.getPrice().subtract(couponAmount));
        }
        int days = 0;
        if (Objects.nonNull(orderSaveBo.getTakeTime()) && Objects.nonNull(orderSaveBo.getBackTime())) {
            days = (int) ChronoUnit.DAYS.between(orderSaveBo.getTakeTime(), orderSaveBo.getBackTime());
            if (days < 1) {
                days = 1;
            }
        }
        carOrder.setRentDays(days);
        carOrder.setFineAmount(BigDecimal.ZERO);
        carOrder.setDeductDeposit(BigDecimal.ZERO);
        if (carOrder.getCouponMoney() == null) {
            carOrder.setCouponMoney(BigDecimal.ZERO);
        }
        carOrder.setPlatformCommission(BigDecimal.ZERO);
        orderService.save(carOrder);
        return Result.success(carOrder);
    }

    @Override
    public Result<IPage<OrderInfoVo>> page(OrderPageBo orderPageBo) {
        Page<CarOrder> initPage = PageUtil.initPage(orderPageBo.getPage(), orderPageBo.getLimit());
        IPage<OrderInfoVo> orderIPage = orderService.getPage(initPage, orderPageBo);
        List<OrderInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(orderIPage.getRecords())) {
            for (CarOrder carOrder : orderIPage.getRecords()) {
                OrderInfoVo vo = new OrderInfoVo();
                BeanUtils.copyProperties(carOrder, vo);
                if (Objects.nonNull(carOrder.getCarInfoId())) {
                    vo.setCarInformation(carInformationService.getInfo(carOrder.getCarInfoId()));
                }
                // 续租信息
                List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                        .eq(RenewInfo::getOrderId, carOrder.getId())
                        .orderByDesc(RenewInfo::getCreateTime));
                if (renewInfoList != null && !renewInfoList.isEmpty()) {
                    vo.setRenewInfoList(renewInfoList);
                }
                // 修改租期的信息
                List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                        .eq(ModifyLease::getOrderId, carOrder.getId())
                        .orderByDesc(ModifyLease::getCreateTime));
                if (modifyLeaseList != null && !modifyLeaseList.isEmpty()) {
                    vo.setModifyLeaseList(modifyLeaseList);
                }
                List<CarVerifySheet> verifySheetList = carVerifySheetMapper.selectList(new LambdaQueryWrapper<CarVerifySheet>()
                        .eq(CarVerifySheet::getOrderId, carOrder.getId()));
                boolean hasFrontImg = verifySheetList.stream()
                        .anyMatch(sheet -> sheet.getType() == 1 && sheet.getVerifyImg() != null);
                boolean hasBackImg = verifySheetList.stream()
                        .anyMatch(sheet -> sheet.getType() == 2 && sheet.getVerifyImg() != null);
                vo.setIsCheck(hasFrontImg ? 1 : 2);
                vo.setIsCheckBack(hasBackImg ? 1 : 2);
                vo.setVerifySheetList(verifySheetList);
                voList.add(vo);
            }
        }
        IPage<OrderInfoVo> voIPage = PageUtil.copyPage(orderIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<IPage<OrderInfoVo>> pages(OrderPageBo orderPageBo) {
        Page<CarOrder> initPage = PageUtil.initPage(orderPageBo.getPage(), orderPageBo.getLimit());
        IPage<OrderInfoVo> orderIPage = orderService.getPages(initPage, orderPageBo);
        List<OrderInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(orderIPage.getRecords())) {
            for (CarOrder carOrder : orderIPage.getRecords()) {
                OrderInfoVo vo = new OrderInfoVo();
                BeanUtils.copyProperties(carOrder, vo);
                if (Objects.nonNull(carOrder.getCarInfoId())) {
                    vo.setCarInformation(carInformationService.getInfo(carOrder.getCarInfoId()));
                }
                // 续租信息
                List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                        .eq(RenewInfo::getOrderId, carOrder.getId())
                        .orderByDesc(RenewInfo::getCreateTime));
                if (renewInfoList != null && !renewInfoList.isEmpty()) {
                    vo.setRenewInfoList(renewInfoList);
                }
                // 修改租期的信息
                List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                        .eq(ModifyLease::getOrderId, carOrder.getId())
                        .orderByDesc(ModifyLease::getCreateTime));
                if (modifyLeaseList != null && !modifyLeaseList.isEmpty()) {
                    vo.setModifyLeaseList(modifyLeaseList);
                }
                List<CarVerifySheet> verifySheetList = carVerifySheetMapper.selectList(new LambdaQueryWrapper<CarVerifySheet>()
                        .eq(CarVerifySheet::getOrderId, carOrder.getId()));
                boolean hasFrontImg = verifySheetList.stream()
                        .anyMatch(sheet -> sheet.getType() == 1 && sheet.getVerifyImg() != null);
                boolean hasBackImg = verifySheetList.stream()
                        .anyMatch(sheet -> sheet.getType() == 2 && sheet.getVerifyImg() != null);
                vo.setIsCheck(hasFrontImg ? 1 : 2);
                vo.setIsCheckBack(hasBackImg ? 1 : 2);
                vo.setVerifySheetList(verifySheetList);
                voList.add(vo);
            }
        }

        IPage<OrderInfoVo> voIPage = PageUtil.copyPage(orderIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<OrderInfoVo> info(OrderInfoBo orderInfoBo) {
        // 订单基础信息
        OrderInfoVo vo = orderService.getInfo(orderInfoBo);
        if (Objects.isNull(vo)) {
            log.error("订单信息不存在: 订单Id: {}, 用户Id: {}", orderInfoBo.getOrderId(), orderInfoBo.getUserId());
            throw new SqxException("ERROR_50009");
        }

        // 续租信息
        List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                .eq(RenewInfo::getOrderId, orderInfoBo.getOrderId())
                .orderByDesc(RenewInfo::getCreateTime));
        if (renewInfoList != null && !renewInfoList.isEmpty()) {
            vo.setRenewInfoList(renewInfoList);
        }
        // 修改租期的信息
        List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                .eq(ModifyLease::getOrderId, orderInfoBo.getOrderId())
                .orderByDesc(ModifyLease::getCreateTime));
        if (modifyLeaseList != null && !modifyLeaseList.isEmpty()) {
            vo.setModifyLeaseList(modifyLeaseList);
        }
        // 车辆信息
        InformationInfoVo carInfo = carInformationService.getInfo(vo.getCarInfoId());
        if (Objects.isNull(carInfo)) {
            log.error("车辆信息不存在, 车辆Id: {}", vo.getCarInfoId());
            throw new SqxException("ERROR_50002");
        }

        // 用户信息
        UserEntity userInfo = userMapper.selectById(vo.getUserId());
        if (Objects.isNull(userInfo)) {
            log.error("用户信息不存在, 用户Id: {}", vo.getUserId());
            throw new SqxException("ERROR_50022");
        }

        vo.setCarInformation(carInfo);
        vo.setUserInfo(userInfo);
        List<CarVerifySheet> verifySheetList = carVerifySheetMapper.selectList(new LambdaQueryWrapper<CarVerifySheet>()
                .eq(CarVerifySheet::getOrderId, orderInfoBo.getOrderId()));
        boolean hasFrontImg = verifySheetList.stream()
                .anyMatch(sheet -> sheet.getType() == 1 && sheet.getVerifyImg() != null);
        boolean hasBackImg = verifySheetList.stream()
                .anyMatch(sheet -> sheet.getType() == 2 && sheet.getVerifyImg() != null);
        vo.setIsCheck(hasFrontImg ? 1 : 2);
        vo.setIsCheckBack(hasBackImg ? 1 : 2);
        vo.setVerifySheetList(verifySheetList);
        return Result.success(vo);
    }

    @Override
    public Result<Void> sendRentalContract(RentalContractSendBo rentalContractSendBo) {
        // TODO
        CarOrder carOrder = orderService.getById(rentalContractSendBo.getOrderId());
        if (carOrder == null) {
            return Result.failed("订单不存在！");
        }
        if (StringUtils.isNotBlank(rentalContractSendBo.getUserEmail())) {
            carOrder.setUserEmail(rentalContractSendBo.getUserEmail());
        }
        if (StringUtils.isNotBlank(rentalContractSendBo.getContractUrl())) {
            carOrder.setContractUrl(rentalContractSendBo.getContractUrl());
        }
        orderService.updateById(carOrder);
        UserEntity userEntity = userMapper.selectById(carOrder.getUserId());
        Messages messageInfo = new Messages();
        messageInfo.setUserId(userEntity.getUserId());
        messageInfo.setUserName(userEntity.getUserName());
        messageInfo.setTitle("您有一条订单通知");
        messageInfo.setContent("商家上传了一份合同，请及时查看");
        messageInfo.setType(2);
        messageInfo.setIsRead(0);
        messageInfo.setCreateTime(LocalDateTime.now());
        messageInfo.setDataId(carOrder.getId());
        messagesMapper.insert(messageInfo);
        if (userEntity.getMaOpenId() != null) {
            List<String> msgList = new ArrayList<>();
            msgList.add("您有一条订单通知");
            msgList.add("商家上传了一份合同，请及时查看");
            SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
            SenInfoCheckUtil.sendMsg(userEntity.getMaOpenId(), one.getParamValue(), msgList, 3);
        }
        if (userEntity.getClientid() != null) {
            userService.pushToSingle("您有一条订单通知", "商家上传了一份合同，请及时查看", userEntity.getClientid());
        }
        return Result.success();
    }

    @Override
    public Result update(OrderUpdateBo orderUpdateBo) {
        CarOrder order = orderService.getById(orderUpdateBo.getOrderId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", orderUpdateBo.getOrderId());
            throw new SqxException("ERROR_50009"); // 订单信息不存在
        }
        if (order.getOrderStatus() != 2 && order.getOrderStatus() != 3) {
            return Result.failed("该订单当前状态不能修改，请检查后重试！");
        }
        if (StringUtils.isNotBlank(orderUpdateBo.getUpdateTakeAddress())) {
            order.setUpdateTakeAddress(orderUpdateBo.getUpdateTakeAddress());
        }
        if (StringUtils.isNotBlank(orderUpdateBo.getUpdateBackAddress())) {
            order.setUpdateBackAddress(orderUpdateBo.getUpdateBackAddress());
        }
        if (StringUtils.isNotBlank(orderUpdateBo.getUpdateTakeLng())) {
            order.setUpdateTakeLng(orderUpdateBo.getUpdateTakeLng());
        }
        if (StringUtils.isNotBlank(orderUpdateBo.getUpdateTakeLat())) {
            order.setUpdateTakeLat(orderUpdateBo.getUpdateTakeLat());
        }
        if (StringUtils.isNotBlank(orderUpdateBo.getUpdateBackLng())) {
            order.setUpdateBackLng(orderUpdateBo.getUpdateBackLng());
        }
        if (StringUtils.isNotBlank(orderUpdateBo.getUpdateBackLat())) {
            order.setUpdateBackLat(orderUpdateBo.getUpdateBackLat());
        }
        int days = 0;
        int days2 = 0;
        if (Objects.nonNull(orderUpdateBo.getTakeTime()) && Objects.nonNull(orderUpdateBo.getBackTime())) {
            days = (int) ChronoUnit.DAYS.between(orderUpdateBo.getTakeTime(), orderUpdateBo.getBackTime());
            if (days < 1) {
                days = 1;
            }
            if (Objects.nonNull(order.getTakeTime()) && Objects.nonNull(order.getBackTime())) {
                days2 = (int) ChronoUnit.DAYS.between(order.getTakeTime(), order.getBackTime());
                if (days2 < 1) {
                    days2 = 1;
                }
            }
            if (days2 < days) {
                ModifyLease modifyLease = new ModifyLease();
                modifyLease.setOrderId(order.getId());
                modifyLease.setLeaseOrderSn(GenUtil.genOrderNo());
                modifyLease.setLeaseTakeTime(orderUpdateBo.getTakeTime());
                modifyLease.setLeaseBackTime(orderUpdateBo.getBackTime());
                modifyLease.setLeaseDays(days);
                modifyLease.setLeaseMoney(orderUpdateBo.getLeasePrice());
                modifyLease.setMoney(orderUpdateBo.getPrice());
                modifyLease.setActualMoney(orderUpdateBo.getActualPrice());
                modifyLease.setCreateTime(LocalDateTime.now());
                modifyLease.setLeaseIsPay(2);
                modifyLeaseMapper.insert(modifyLease);
            } else if (days2 == days) {
                ModifyLease modifyLease = new ModifyLease();
                modifyLease.setOrderId(order.getId());
                modifyLease.setLeaseOrderSn(order.getOrderNo());
                modifyLease.setLeaseTakeTime(orderUpdateBo.getTakeTime());
                modifyLease.setLeaseBackTime(orderUpdateBo.getBackTime());
                modifyLease.setLeaseDays(days);
                modifyLease.setLeaseMoney(order.getLeasePrice());
                modifyLease.setMoney(order.getPrice());
                modifyLease.setActualMoney(order.getActualPrice());
                modifyLease.setCreateTime(LocalDateTime.now());
                modifyLease.setLeaseIsPay(1);
                modifyLease.setLeasePayType(order.getPayType());
                modifyLease.setLeasePayTime(order.getPayTime());
                modifyLeaseMapper.insert(modifyLease);
            }
        }
        if (order.getRemark() != null) {
            order.setRemark(" ");
        }
        order.setIsApproval(3);
        orderService.updateById(order);
        return Result.success();
    }

    @Override
    public Result<Void> delay(OrderUpdateBo orderUpdateBo) {
        CarOrder order = orderService.getById(orderUpdateBo.getOrderId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", orderUpdateBo.getOrderId());
            throw new SqxException("ERROR_50009"); // 订单信息不存在
        }
        if (order.getOrderStatus() != 2 && order.getOrderStatus() != 3) {
            return Result.failed("该订单当前状态不能续租，请检查后重试！");
        }
        int days = 0;
        if (Objects.isNull(orderUpdateBo.getTakeTime()) && Objects.nonNull(orderUpdateBo.getBackTime())) {
            RenewInfo renewInfo = new RenewInfo();
            renewInfo.setTakeTime(order.getBackTime());
            renewInfo.setBackTime(orderUpdateBo.getBackTime());
            days = (int) ChronoUnit.DAYS.between(order.getBackTime(), orderUpdateBo.getBackTime());
            UserEntity user = userMapper.selectById(order.getUserId());
            if (user != null && user.getIsVip() == 1) {
                CarInformation carInfo = carInformationService.getById(order.getCarInfoId());
                if (carInfo != null) {
                    renewInfo.setRenewPrice(carInfo.getVipPrice().multiply(new BigDecimal(days)));
                }
            } else {
                CarInformation carInfo = carInformationService.getById(order.getCarInfoId());
                if (carInfo != null) {
                    renewInfo.setRenewPrice(new BigDecimal(carInfo.getPrice()).multiply(new BigDecimal(days)));
                }
            }
            renewInfo.setRenewDays(days);
            renewInfo.setOrderNumber(GenUtil.genOrderNo());
            renewInfo.setOrderId(order.getId());
            renewInfo.setCreateTime(LocalDateTime.now());
            renewInfoMapper.insert(renewInfo);
        }
        if (order.getRemark() != null) {
            order.setRemark(" ");
        }
        order.setIsApproval(3);
        orderService.updateById(order);
        return Result.success();
    }

    @Override
    public Result<Void> examine(OrderExamineBo orderExamineBo) {
        // 校验用户是否是店铺所有人
        CarOrder order = orderService.getById(orderExamineBo.getOrderId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", orderExamineBo.getOrderId());
            throw new SqxException("ERROR_50009"); // 订单信息不存在
        }

        CarShop shop = shopService.getById(order.getShopId());
        if (Objects.isNull(shop)) {
            log.error("店铺信息不存在, 店铺id: {}", order.getShopId());
            throw new SqxException("ERROR_50024"); // 店铺信息不存在
        }

        if (!Objects.equals(orderExamineBo.getUserId(), shop.getUserId())) {
            log.error("操作人【{}】不是店铺所有人，不能审核订单【{}】", orderExamineBo.getUserId(), orderExamineBo.getOrderId());
            throw new SqxException("ERROR_50025");
        }
        UpdateWrapper<CarOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", orderExamineBo.getOrderId());
        if (StringUtils.isNotBlank(orderExamineBo.getRemark())) {
            updateWrapper.set("remark", orderExamineBo.getRemark());
        }
        if (Objects.equals(orderExamineBo.getStatus(), OrderExamineStatus.PASS.code())) {
            updateWrapper.set("is_approval", 1);
        } else if (Objects.equals(orderExamineBo.getStatus(), OrderExamineStatus.REFUSE.code())) {
            updateWrapper.set("is_approval", 2);
        }
        // 修改取车地点审核拒绝
        if (orderExamineBo.getType() == 1) {
            if (orderExamineBo.getStatus() == 2) {
                updateWrapper.setSql("update_take_address = NULL");
                updateWrapper.setSql("update_take_lat = NULL");
                updateWrapper.setSql("update_take_lng = NULL");
            } else if (orderExamineBo.getStatus() == 1) {
                updateWrapper.set("take_address", order.getUpdateTakeAddress());
                updateWrapper.set("take_lat", order.getUpdateTakeLat());
                updateWrapper.set("take_lng", order.getUpdateTakeLng());
                updateWrapper.setSql("update_take_address = NULL");
                updateWrapper.setSql("update_take_lat = NULL");
                updateWrapper.setSql("update_take_lng = NULL");
            }
            // 修改租期审核拒绝
        } else if (orderExamineBo.getType() == 2) {
            if (orderExamineBo.getStatus() == 2) {
                List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                        .eq(ModifyLease::getOrderId, orderExamineBo.getOrderId())
                        .orderByDesc(ModifyLease::getCreateTime));
                if (modifyLeaseList != null && !modifyLeaseList.isEmpty()) {
                    Long modifyLeaseId = modifyLeaseList.get(0).getId();
                    if (modifyLeaseId != null) {
                        modifyLeaseMapper.deleteById(modifyLeaseId);
                    }
                }
            } else {
                List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                        .eq(ModifyLease::getOrderId, orderExamineBo.getOrderId())
                        .orderByDesc(ModifyLease::getCreateTime));
                if (modifyLeaseList != null && !modifyLeaseList.isEmpty()) {
                    ModifyLease modifyLease = modifyLeaseList.get(0);
                    int days = 0;
                    int days2 = 0;
                    if (Objects.nonNull(order.getTakeTime()) && Objects.nonNull(order.getBackTime())) {
                        days = (int) ChronoUnit.DAYS.between(order.getTakeTime(), order.getBackTime());
                        if (days < 1) {
                            days = 1;
                        }
                        if (Objects.nonNull(modifyLease.getLeaseTakeTime()) && Objects.nonNull(modifyLease.getLeaseBackTime())) {
                            days2 = (int) ChronoUnit.DAYS.between(modifyLease.getLeaseTakeTime(), modifyLease.getLeaseBackTime());
                            if (days2 < 1) {
                                days2 = 1;
                            }
                        }
                        if (days2 == days) {
                            updateWrapper.set("take_time", modifyLease.getLeaseTakeTime());
                            updateWrapper.set("back_time", modifyLease.getLeaseBackTime());
                        }
                    }
                }
            }
            // 修改还车地点审核拒绝
        } else if (orderExamineBo.getType() == 3) {
            if (orderExamineBo.getStatus() == 2) {
                updateWrapper.setSql("update_back_address = NULL");
                updateWrapper.setSql("update_back_lat = NULL");
                updateWrapper.setSql("update_back_lng = NULL");
            } else if (orderExamineBo.getStatus() == 1) {
                updateWrapper.set("back_address", order.getUpdateBackAddress());
                updateWrapper.set("back_lat", order.getUpdateBackLat());
                updateWrapper.set("back_lng", order.getUpdateBackLng());
                updateWrapper.setSql("update_back_address = NULL");
                updateWrapper.setSql("update_back_lat = NULL");
                updateWrapper.setSql("update_back_lng = NULL");
            }
            // 续租审核拒绝
        } else if (orderExamineBo.getType() == 4) {
            if (orderExamineBo.getStatus() == 2) {
                List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                        .eq(RenewInfo::getOrderId, orderExamineBo.getOrderId())
                        .orderByDesc(RenewInfo::getCreateTime));
                if (renewInfoList != null && !renewInfoList.isEmpty()) {
                    Long renewInfoId = renewInfoList.get(0).getId();
                    if (renewInfoId != null) {
                        renewInfoMapper.deleteById(renewInfoId);
                    }
                }
            }
        }
        if (orderExamineBo.getStatus() == 1) {
            updateWrapper.setSql("remark = NULL");
        }
        orderService.update(new CarOrder(), updateWrapper);
        if (orderExamineBo.getStatus() == 2) {
            UserEntity userEntity = userMapper.selectById(order.getUserId());
            if (userEntity != null) {
                Messages messageInfos = new Messages();
                messageInfos.setUserId(userEntity.getUserId());
                messageInfos.setUserName(userEntity.getUserName());
                messageInfos.setTitle("订单审核通知");
                messageInfos.setContent("商家已审核您提交的订单，请查看");
                messageInfos.setType(2);
                messageInfos.setIsRead(0);
                messageInfos.setCreateTime(LocalDateTime.now());
                messageInfos.setDataId(order.getId());
                messagesMapper.insert(messageInfos);
                if (userEntity.getMaOpenId() != null) {
                    List<String> msgList = new ArrayList<>();
                    msgList.add("订单审核通知");
                    msgList.add("商家已审核您提交的订单，请查看");
                    SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
                    SenInfoCheckUtil.sendMsg(userEntity.getMaOpenId(), one.getParamValue(), msgList, 3);
                }
                if (userEntity.getClientid() != null) {
                    userService.pushToSingle("订单审核通知", "商家已审核您提交的订单，请查看", userEntity.getClientid());
                }
            }
        }
        return Result.success();
    }

    @Override
    public Result<ShopOrderDataVo> shopOrderData(ShopOrderDataBo shopOrderDataBo) {
        QueryWrapper<CarOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarOrder::getShopId, shopOrderDataBo.getShopId());

        List<CarOrder> orderList = orderService.list(queryWrapper);
        if (CollectionUtils.isEmpty(orderList)) {
            ShopOrderDataVo vo = new ShopOrderDataVo();
            vo.setWaitPickupCarNum(0L);
            vo.setTowardNum(0L);
            vo.setReturnedCarNum(0L);
            vo.setCanceledNum(0L);
            vo.setRenewalNum(0L);
            vo.setUpdateReturnedCarNum(0L);
            vo.setUpdateTakeCarNum(0L);
            vo.setUpdateTakeAndReturnTimeNum(0L);
            return Result.success(vo);
        }
        List<CarOrder> carOrders = orderList.stream()
                .filter(order -> order.getOrderStatus() == 3 && Objects.equals(order.getIsApproval(), 3))
                .collect(Collectors.toList());
        List<CarOrder> carOrders2 = orderList.stream()
                .filter(order -> order.getUpdateTakeAddress() != null && Objects.equals(order.getIsApproval(), 3))
                .collect(Collectors.toList());
        List<CarOrder> carOrders3 = orderList.stream()
                .filter(order -> order.getUpdateBackAddress() != null && Objects.equals(order.getIsApproval(), 3))
                .collect(Collectors.toList());
        List<CarOrder> carOrders4 = orderList.stream()
                .filter(order -> order.getOrderStatus() == 2 && Objects.equals(order.getIsApproval(), 3))
                .collect(Collectors.toList());
        // 待取车数量
        long waitPickupCarNum = countOrderNum(orderList, OrderStatus.WAIT_PICKUP_CAR.code());
        // 进行中数量
        long towardNum = countOrderNum(orderList, OrderStatus.TOWARD.code());
        // 已还车数量
        long returnedCarNum = countOrderNum(orderList, OrderStatus.RETURNED_CAR.code());
        // 已取消数量
        long canceledNum = countOrderNum(orderList, OrderStatus.CANCELED.code());
        // 续时订单数量
        long renewalNum = carOrders.size();
        // 修改还车地点数量
        long updateReturnedCarNum = carOrders3.size();
        // 修改取车地点数量
        long updateTakeCarNum = carOrders2.size();
        // 修改取还时间的订单数量
        long updateTakeAndReturnTimeNum = carOrders4.size();
        ShopOrderDataVo vo = new ShopOrderDataVo();
        vo.setWaitPickupCarNum(waitPickupCarNum);
        vo.setTowardNum(towardNum);
        vo.setReturnedCarNum(returnedCarNum);
        vo.setCanceledNum(canceledNum);
        vo.setRenewalNum(renewalNum);
        vo.setUpdateReturnedCarNum(updateReturnedCarNum);
        vo.setUpdateTakeCarNum(updateTakeCarNum);
        vo.setUpdateTakeAndReturnTimeNum(updateTakeAndReturnTimeNum);
        return Result.success(vo);
    }

    @Override
    public Result balanceContinuePay(CarOrder carOrder, Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            log.error("用户信息不存在, 用户id: {}", userId);
            return Result.failed("用户信息不存在，请重新登录！");
        }
        CarOrder order = orderService.getById(carOrder.getId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (!Objects.equals(order.getOrderStatus(), OrderStatus.TOWARD.code())) {
            log.error("订单【{}】状态异常, 不可进行余额支付", order.getId());
            return Result.failed("订单状态异常，暂不能支付！");
        }
        if (order.getActualPrice().compareTo(BigDecimal.ZERO) < 0) {
            log.error("订单【{}】金额异常, 不可进行余额支付", order.getId());
            return Result.failed("订单金额异常，暂不能支付！");
        }
        if (!Objects.equals(order.getUserId(), userId)) {
            return Result.failed("您无权操作此订单！");
        }
        UserWallet wallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userId));
        if (wallet == null) {
            wallet = new UserWallet();
            wallet.setUserId(userId);
            wallet.setAmount(BigDecimal.ZERO);
            wallet.setShopAmount(BigDecimal.ZERO);
            wallet.setCreateTime(LocalDateTime.now());
            userWalletMapper.insert(wallet);
        }
        List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                .eq(RenewInfo::getOrderId, order.getId())
                .orderByDesc(RenewInfo::getCreateTime));
        if (!renewInfoList.isEmpty()) {
            RenewInfo renewInfo = renewInfoList.get(0);
            if (renewInfo.getIsPay() == 1) {
                return Result.failed("此订单已支付！");
            }
            if (wallet.getAmount().compareTo(renewInfo.getRenewPrice()) < 0) {
                log.error("用户【{}】钱包余额不足, 订单【{}】金额: {}", userId, order.getId(), order.getActualPrice());
                return Result.failed("用户钱包余额不足！");
            }
            renewInfo.setIsPay(1);
            renewInfo.setPayType(9);
            renewInfo.setPayTime(LocalDateTime.now());
            renewInfoMapper.updateById(renewInfo);
            userWalletMapper.decr(userId, renewInfo.getRenewPrice());
            PayDetails payDetails = new PayDetails();
            payDetails.setUserId(userId);
            payDetails.setPlatform("6");
            payDetails.setOrderNo(renewInfo.getOrderNumber());
            payDetails.setAmount(renewInfo.getRenewPrice());
            payDetails.setBusinessType(1);
            payDetails.setState(1);
            payDetails.setPayTime(renewInfo.getPayTime());
            payDetails.setCreateTime(LocalDateTime.now());
            payDetails.setRelationId(order.getId());
            payDetails.setExtend(String.valueOf(order.getShopId()));
            payDetailsMapper.insert(payDetails);
            UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
            userWalletTransaction.setUserId(order.getUserId());
            userWalletTransaction.setTransactionType(2);
            userWalletTransaction.setDirection(2);
            userWalletTransaction.setStatus(2);
            userWalletTransaction.setBizType(2);
            userWalletTransaction.setBizId(order.getId());
            userWalletTransaction.setTitle("支付续租订单");
            userWalletTransaction.setDescription("余额支付续租订单: " + renewInfo.getOrderNumber());
            userWalletTransaction.setType(1);
            userWalletTransaction.setAmount(renewInfo.getRenewPrice());
            userWalletTransactionMapper.insert(userWalletTransaction);
            return Result.success();
        }
        return Result.failed("支付失败，未找到续租信息");
    }

    @Override
    public Result violation(OrderUpdateBo orderUpdateBo, Long userId) {
        CarOrder carOrder = orderService.getById(orderUpdateBo.getOrderId());
        if (carOrder == null) {
            return Result.failed("未找到订单信息");
        }
        LocalDateTime now = LocalDateTime.now();
        // 如果订单已完成，设置最晚多久可以上传违章信息
        int lastDay = Integer.parseInt(sysConfigDao.queryByKey("upload_information").getParamValue());
        // 默认使用订单原计划还车时间
        LocalDateTime finalBackTime = carOrder.getBackTime();
        // 优先使用续租或改签的实际还车时间，取最新的一条
        List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                .eq(RenewInfo::getOrderId, carOrder.getId())
                .orderByDesc(RenewInfo::getCreateTime));
        if (!renewInfoList.isEmpty()) {
            finalBackTime = renewInfoList.get(0).getBackTime();
        } else {
            List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                    .eq(ModifyLease::getOrderId, carOrder.getId())
                    .orderByDesc(ModifyLease::getCreateTime));
            if (!modifyLeaseList.isEmpty()) {
                finalBackTime = modifyLeaseList.get(0).getLeaseBackTime();
            }
        }
        LocalDateTime deadline = finalBackTime.plusDays(lastDay);
        if (carOrder.getOrderStatus() == 4 && now.isAfter(deadline)) {
            return Result.failed("您已超过最晚上传违章信息时间（期限：" + lastDay + "天）");
        }
        if (Objects.isNull(orderUpdateBo.getFineAmount())) {
            return Result.failed("请填写违章金额");
        }
        if (Objects.isNull(orderUpdateBo.getFineUrl())) {
            return Result.failed("请上传违章图片");
        }
        // 扣除违章押金
        BigDecimal deductMoney = orderUpdateBo.getFineAmount();
        carOrder.setFineAmount(deductMoney);
        if (carOrder.getFineUrl() == null) {
            carOrder.setFineUrl(orderUpdateBo.getFineUrl());
        } else {
            carOrder.setFineUrl(carOrder.getFineUrl() + "," + orderUpdateBo.getFineUrl());
        }
        if (orderService.updateById(carOrder)) {
            return Result.success();
        }
        return Result.failed();
    }

    @Override
    public Result shopHomeData(ShopOrderDataBo shopOrderDataBo) {
        Map<String, Object> map = new HashMap<>();
        // 获取用户总收益
        BigDecimal totalMoney = BigDecimal.ZERO;
        UserWallet wallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, shopOrderDataBo.getUserId()));
        if (wallet != null) {
            BigDecimal pendingMerchantCash = cashOutMapper.selectMerchantPendingByUserId(shopOrderDataBo.getUserId());
            if (pendingMerchantCash.compareTo(BigDecimal.ZERO) > 0) {
                totalMoney = wallet.getShopAmount().subtract(pendingMerchantCash);
            } else {
                totalMoney = wallet.getShopAmount();
            }
        }
        // 获取用户总车辆
        int totalCar = 0;
        totalCar = carInformationService.list(new LambdaQueryWrapper<CarInformation>()
                .eq(CarInformation::getShopId, shopOrderDataBo.getShopId())).size();
        // 获取用户订单量
        int totalOrder = 0;
        totalOrder = orderService.list(new LambdaQueryWrapper<CarOrder>()
                .eq(CarOrder::getShopId, shopOrderDataBo.getShopId())).size();
        // 获取剩余空闲车辆
        int totalFreeCar = 0;
        totalFreeCar = carInformationService.list(new LambdaQueryWrapper<CarInformation>()
                .eq(CarInformation::getShopId, shopOrderDataBo.getShopId())
                .eq(CarInformation::getStatus, 1)).size();
        map.put("totalMoney", totalMoney);
        map.put("totalCar", totalCar);
        map.put("totalOrder", totalOrder);
        map.put("totalFreeCar", totalFreeCar);
        return Result.success(map);
    }

    @Override
    public Result shopRevenueData(ShopOrderDataBo shopRevenueDataBo) {
        Map<String, Object> map = new HashMap<>();
        // 累计收益
        BigDecimal totalMoney = BigDecimal.ZERO;
        UserWallet wallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, shopRevenueDataBo.getUserId()));
        if (wallet != null) {
            BigDecimal pendingMerchantCash = cashOutMapper.selectMerchantPendingByUserId(shopRevenueDataBo.getUserId());
            if (pendingMerchantCash.compareTo(BigDecimal.ZERO) > 0) {
                totalMoney = wallet.getShopAmount().subtract(pendingMerchantCash);
            } else {
                totalMoney = wallet.getShopAmount();
            }
        }
        // 今日预估收益
        BigDecimal todayMoney = BigDecimal.ZERO;
        todayMoney = carOrderMapper.selectTodayMoney(shopRevenueDataBo.getShopId());
        // 本月预估收益
        BigDecimal monthMoney = BigDecimal.ZERO;
        monthMoney = carOrderMapper.selectMonthMoney(shopRevenueDataBo.getShopId());

        //本月预估提现
        BigDecimal monthCash = BigDecimal.ZERO;
        monthCash = cashOutMapper.selectMonthCash(shopRevenueDataBo.getUserId());
        map.put("totalMoney", totalMoney);
        map.put("todayMoney", todayMoney);
        map.put("monthMoney", monthMoney);
        map.put("monthCash", monthCash);
        return Result.success(map);
    }

    @Override
    public Result getPersonalFunds(Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            return Result.failed("用户信息不存在，请重新登录！");
        }
        // 可用资金
        UserWallet wallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userId));
        BigDecimal walletMoney = BigDecimal.ZERO;
        // 总资金
        BigDecimal totalMoney = BigDecimal.ZERO;
        BigDecimal orderMoney = carOrderMapper.selectFundsByUserId(userId);
        if (wallet != null) {
            walletMoney = wallet.getAmount();
            totalMoney = wallet.getAmount().add(orderMoney);
        }
        // 冻结资金
        BigDecimal freezeMoney = BigDecimal.ZERO;
        freezeMoney = orderMoney;
        Map<String, Object> map = new HashMap<>();
        map.put("walletMoney", walletMoney);
        map.put("freezeMoney", freezeMoney);
        map.put("totalMoney", totalMoney);
        return Result.success(map);
    }

    @Override
    public Result shopCancelOrder(CarOrder carOrder, Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            log.error("用户信息不存在, 用户id: {}", userId);
            return Result.failed("用户信息不存在，请重新登录！");
        }
        LocalDateTime now = LocalDateTime.now();
        CarShop shop = carShopMapper.selectOne(new LambdaQueryWrapper<CarShop>()
                .eq(CarShop::getUserId, userId)
                .eq(CarShop::getId, carOrder.getShopId()));
        if (Objects.isNull(shop)) {
            log.error("商户信息不存在, 商户id: {}", carOrder.getShopId());
            return Result.failed("商户信息不存在！");
        }
        if (!Objects.equals(shop.getUserId(), userId)) {
            return Result.failed("您无权操作此订单！");
        }
        CarOrder order = orderService.getById(carOrder.getId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (order.getOrderStatus() != 1 && order.getOrderStatus() != 2) {
            return Result.failed("订单状态异常！");
        }
        if (order.getOrderStatus() == 1) {
            order.setOrderStatus(7);
            order.setUpdateTime(LocalDateTime.now());
            orderService.updateById(order);
            UserEntity userEntity = userMapper.selectById(order.getUserId());
            if (userEntity != null) {
                Messages messageInfos = new Messages();
                messageInfos.setUserId(userEntity.getUserId());
                messageInfos.setUserName(userEntity.getUserName());
                messageInfos.setTitle("取消订单通知");
                messageInfos.setContent("商家取消了您的订单，请查看");
                messageInfos.setType(2);
                messageInfos.setIsRead(0);
                messageInfos.setCreateTime(LocalDateTime.now());
                messageInfos.setDataId(carOrder.getId());
                messagesMapper.insert(messageInfos);
                if (userEntity.getMaOpenId() != null) {
                    List<String> msgList = new ArrayList<>();
                    msgList.add("取消订单通知");
                    msgList.add("商家取消了您的订单，请查看");
                    SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
                    SenInfoCheckUtil.sendMsg(userEntity.getMaOpenId(), one.getParamValue(), msgList, 3);
                }
                if (userEntity.getClientid() != null) {
                    userService.pushToSingle("取消订单通知", "商家取消了您的订单，请查看", userEntity.getClientid());
                }
            }
            return Result.success("订单已取消！");
        } else if (order.getOrderStatus() == 2) {
            // 如果取车时间在当前时间之前，扣除违约金
            if (order.getTakeTime().isBefore(now)) {
                // 违约金百分比
                String penalty = sysConfigDao.selectById(95).getParamValue();
                BigDecimal penaltyPrice = order.getDepositPrice().multiply(new BigDecimal(penalty));
                BigDecimal finalPrice = order.getActualPrice().subtract(penaltyPrice);
                if (order.getPayType() == 1 || order.getPayType() == 2 || order.getPayType() == 3) {
                    boolean refund = wxService.refund(order.getOrderNo(), finalPrice);
                    if (!refund) {
                        return Result.failed("微信退款失败！");
                    }
                } else if (order.getPayType() == 4 || order.getPayType() == 5) {
                    boolean refund = aliPayService.aliRefund(order.getOrderNo(), finalPrice);
                    if (!refund) {
                        return Result.failed("支付宝退款失败！");
                    }
                } else {
                    UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                            .eq(UserWallet::getUserId, order.getUserId()));
                    if (userWallet == null) {
                        userWallet = new UserWallet();
                        userWallet.setUserId(order.getUserId());
                        userWallet.setAmount(BigDecimal.ZERO);
                        userWallet.setShopAmount(BigDecimal.ZERO);
                        userWallet.setCreateTime(LocalDateTime.now());
                        userWalletMapper.insert(userWallet);
                    }
                    userWalletMapper.incr(order.getUserId(), finalPrice);
                }
                UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                userWalletTransaction.setUserId(order.getUserId());
                userWalletTransaction.setTransactionType(3);
                userWalletTransaction.setDirection(1);
                userWalletTransaction.setStatus(2);
                userWalletTransaction.setBizType(5);
                userWalletTransaction.setBizId(order.getId());
                userWalletTransaction.setTitle("取消订单退款");
                userWalletTransaction.setDescription("取消订单退款: " + order.getOrderNo());
                userWalletTransaction.setType(1);
                userWalletTransaction.setAmount(finalPrice);
                userWalletTransactionMapper.insert(userWalletTransaction);
            } else {
                if (order.getPayType() == 1 || order.getPayType() == 2 || order.getPayType() == 3) {
                    boolean refund = wxService.refund(order.getOrderNo(), order.getActualPrice());
                    if (!refund) {
                        return Result.failed("微信退款失败！");
                    }
                } else if (order.getPayType() == 4 || order.getPayType() == 5) {
                    boolean refund = aliPayService.aliRefund(order.getOrderNo(), order.getActualPrice());
                    if (!refund) {
                        return Result.failed("支付宝退款失败！");
                    }
                } else {
                    UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                            .eq(UserWallet::getUserId, order.getUserId()));
                    if (userWallet == null) {
                        userWallet = new UserWallet();
                        userWallet.setUserId(order.getUserId());
                        userWallet.setAmount(BigDecimal.ZERO);
                        userWallet.setShopAmount(BigDecimal.ZERO);
                        userWallet.setCreateTime(LocalDateTime.now());
                        userWalletMapper.insert(userWallet);
                    }
                    userWalletMapper.incr(order.getUserId(), order.getActualPrice());
                }
                if (order.getCouponId() != null) {
                    UserCoupon userCoupon = userCouponMapper.selectOne(new LambdaQueryWrapper<UserCoupon>()
                            .eq(UserCoupon::getCouponId, order.getCouponId()));
                    if (userCoupon != null) {
                        if (userCoupon.getStatus() == 1) {
                            userCoupon.setStatus(0);
                            userCouponMapper.updateById(userCoupon);
                        }
                    }
                }
                UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                userWalletTransaction.setUserId(order.getUserId());
                userWalletTransaction.setTransactionType(3);
                userWalletTransaction.setDirection(1);
                userWalletTransaction.setStatus(2);
                userWalletTransaction.setBizType(5);
                userWalletTransaction.setBizId(order.getId());
                userWalletTransaction.setTitle("取消订单退款");
                userWalletTransaction.setDescription("取消订单退款: " + order.getOrderNo());
                userWalletTransaction.setType(1);
                userWalletTransaction.setAmount(order.getActualPrice());
                userWalletTransactionMapper.insert(userWalletTransaction);
            }
            order.setOrderStatus(7);
            order.setUpdateTime(LocalDateTime.now());
            if (orderService.updateById(order)) {
                PayDetails payDetails = payDetailsMapper.selectByOrderNo(order.getOrderNo());
                if (payDetails != null) {
                    payDetails.setState(3);
                    payDetailsMapper.updateById(payDetails);
                }
                Messages messageInfo = new Messages();
                messageInfo.setUserId(user.getUserId());
                messageInfo.setUserName(user.getUserName());
                messageInfo.setTitle("取消订单通知");
                messageInfo.setContent("您已成功取消订单");
                messageInfo.setType(2);
                messageInfo.setIsRead(0);
                messageInfo.setCreateTime(LocalDateTime.now());
                messageInfo.setDataId(carOrder.getId());
                messagesMapper.insert(messageInfo);
                UserEntity userEntity1 = userMapper.selectById(order.getUserId());
                if (userEntity1 != null) {
                    Messages messageInfos = new Messages();
                    messageInfos.setUserId(userEntity1.getUserId());
                    messageInfos.setUserName(userEntity1.getUserName());
                    messageInfos.setTitle("取消订单通知");
                    messageInfos.setContent("商家取消了您的订单，请查看");
                    messageInfos.setType(2);
                    messageInfos.setIsRead(0);
                    messageInfos.setCreateTime(LocalDateTime.now());
                    messageInfos.setDataId(carOrder.getId());
                    messagesMapper.insert(messageInfos);
                    if (userEntity1.getMaOpenId() != null) {
                        List<String> msgList = new ArrayList<>();
                        msgList.add("取消订单通知");
                        msgList.add("商家取消了您的订单，请查看");
                        SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
                        SenInfoCheckUtil.sendMsg(userEntity1.getMaOpenId(), one.getParamValue(), msgList, 3);
                    }
                    if (userEntity1.getClientid() != null) {
                        userService.pushToSingle("取消订单通知", "商家取消了您的订单，请查看", userEntity1.getClientid());
                    }
                }
                CarShop carShop = carShopMapper.selectById(order.getShopId());
                if (carShop != null) {
                    UserEntity userEntity = userMapper.selectById(carShop.getUserId());
                    if (userEntity != null) {
                        Messages messageInfos = new Messages();
                        messageInfos.setUserId(userEntity.getUserId());
                        messageInfos.setUserName(userEntity.getUserName());
                        messageInfos.setTitle("取消订单通知");
                        messageInfos.setContent("您已取消客户的订单");
                        messageInfos.setType(2);
                        messageInfos.setIsRead(0);
                        messageInfos.setCreateTime(LocalDateTime.now());
                        messageInfos.setDataId(carOrder.getId());
                        messagesMapper.insert(messageInfos);
                        if (userEntity.getMaOpenId() != null) {
                            List<String> msgList = new ArrayList<>();
                            msgList.add("取消订单通知");
                            msgList.add("您已取消客户的订单");
                            SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
                            SenInfoCheckUtil.sendMsg(userEntity.getMaOpenId(), one.getParamValue(), msgList, 3);
                        }
                        if (userEntity.getClientid() != null) {
                            userService.pushToSingle("取消订单通知", "您已取消客户的订单", userEntity.getClientid());
                        }
                    }
                }
            }
            return Result.success();
        } else {
            log.error("订单状态异常，不能取消，订单id: {}", carOrder.getId());
            return Result.failed("当前订单状态不能取消！");
        }
    }

    @Override
    public Result balancePayModify(CarOrder carOrder, Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            log.error("用户信息不存在, 用户id: {}", userId);
            return Result.failed("用户信息不存在，请重新登录！");
        }
        CarOrder order = orderService.getById(carOrder.getId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (!Objects.equals(order.getUserId(), userId)) {
            return Result.failed("您无权操作此订单！");
        }
        List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                .eq(ModifyLease::getOrderId, order.getId())
                .orderByDesc(ModifyLease::getCreateTime));
        if (modifyLeaseList != null && !modifyLeaseList.isEmpty()) {
            ModifyLease modifyLease = modifyLeaseList.get(0);
            if (modifyLease.getLeaseIsPay() == 1) {
                return Result.failed("此订单已支付，请勿重复支付！");
            }
            if (modifyLease.getActualMoney().compareTo(BigDecimal.ZERO) < 0) {
                log.error("订单【{}】金额异常, 暂不能进行余额支付", order.getId());
                return Result.failed("订单金额异常，暂不能支付！");
            }
            UserWallet wallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                    .eq(UserWallet::getUserId, userId));
            if (wallet == null) {
                wallet = new UserWallet();
                wallet.setUserId(userId);
                wallet.setAmount(BigDecimal.ZERO);
                wallet.setShopAmount(BigDecimal.ZERO);
                wallet.setCreateTime(LocalDateTime.now());
                userWalletMapper.insert(wallet);
            }
            if (wallet.getAmount().compareTo(order.getActualPrice()) < 0) {
                log.error("用户【{}】钱包余额不足, 订单【{}】金额: {}", userId, order.getId(), order.getActualPrice());
                return Result.failed("用户钱包余额不足！");
            }
            if (wallet.getAmount().compareTo(modifyLease.getActualMoney()) < 0) {
                log.error("用户【{}】余额不足, 订单【{}】金额: {}", userId, order.getId(), order.getActualPrice());
                return Result.failed("用户余额不足！");
            }
            modifyLease.setLeaseIsPay(1);
            modifyLease.setLeasePayTime(LocalDateTime.now());
            modifyLease.setLeasePayType(9);
            int result = modifyLeaseMapper.updateById(modifyLease);
            if (result > 0) {
                userWalletMapper.decr(userId, modifyLease.getActualMoney());
                PayDetails payDetails = new PayDetails();
                payDetails.setUserId(userId);
                payDetails.setPlatform("6");
                payDetails.setOrderNo(modifyLease.getLeaseOrderSn());
                payDetails.setAmount(modifyLease.getActualMoney());
                payDetails.setBusinessType(2);
                payDetails.setState(1);
                payDetails.setPayTime(order.getPayTime());
                payDetails.setCreateTime(LocalDateTime.now());
                payDetails.setRelationId(modifyLease.getOrderId());
                payDetails.setExtend(String.valueOf(order.getShopId()));
                payDetailsMapper.insert(payDetails);
                UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                userWalletTransaction.setUserId(order.getUserId());
                userWalletTransaction.setTransactionType(2);
                userWalletTransaction.setDirection(2);
                userWalletTransaction.setStatus(2);
                userWalletTransaction.setBizType(2);
                userWalletTransaction.setBizId(order.getId());
                userWalletTransaction.setTitle("支付修改订单");
                userWalletTransaction.setDescription("余额支付修改订单: " + modifyLease.getLeaseOrderSn());
                userWalletTransaction.setType(1);
                userWalletTransaction.setAmount(order.getActualPrice());
                userWalletTransactionMapper.insert(userWalletTransaction);
                Messages messageInfo = new Messages();
                messageInfo.setUserId(user.getUserId());
                messageInfo.setUserName(user.getUserName());
                messageInfo.setTitle("支付修改订单");
                messageInfo.setContent("余额支付修改订单: " + modifyLease.getLeaseOrderSn());
                messageInfo.setType(2);
                messageInfo.setIsRead(0);
                messageInfo.setCreateTime(LocalDateTime.now());
                messageInfo.setDataId(carOrder.getId());
                messagesMapper.insert(messageInfo);
                return Result.success();
            }
        }
        return Result.failed();
    }

    @Override
    public Result balancePay(CarOrder carOrder, Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            log.error("用户信息不存在, 用户id: {}", userId);
            return Result.failed("用户信息不存在，请重新登录！");
        }
        CarOrder order = orderService.getById(carOrder.getId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (!Objects.equals(order.getOrderStatus(), OrderStatus.WAIT_PAY.code())) {
            log.error("订单【{}】状态异常, 不可进行余额支付", order.getId());
            return Result.failed("订单状态异常，暂不能支付！");
        }
        if (order.getActualPrice().compareTo(BigDecimal.ZERO) < 0) {
            log.error("订单【{}】金额异常, 不可进行余额支付", order.getId());
            return Result.failed("订单金额异常，暂不能支付！");
        }
        if (!Objects.equals(order.getUserId(), userId)) {
            return Result.failed("您无权操作此订单！");
        }
        CarInformation carInformation = carInformationService.getById(order.getCarInfoId());
        if (carInformation != null && carInformation.getStatus() != 1) {
            return Result.failed("该车辆已被租赁，请选择其他车辆");
        }
        UserWallet wallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userId));
        if (wallet == null) {
            wallet = new UserWallet();
            wallet.setUserId(userId);
            wallet.setAmount(BigDecimal.ZERO);
            wallet.setShopAmount(BigDecimal.ZERO);
            wallet.setCreateTime(LocalDateTime.now());
            userWalletMapper.insert(wallet);
        }
        if (wallet.getAmount().compareTo(order.getActualPrice()) < 0) {
            log.error("用户【{}】钱包余额不足, 订单【{}】金额: {}", userId, order.getId(), order.getActualPrice());
            return Result.failed("用户钱包余额不足！");
        }
        order.setPayType(9);
        order.setOrderStatus(OrderStatus.WAIT_PICKUP_CAR.code());
        order.setPayTime(LocalDateTime.now());
        order.setOrderIsPay(1);
        orderService.updateById(order);
        userWalletMapper.decr(userId, order.getActualPrice());
        PayDetails payDetails = new PayDetails();
        payDetails.setUserId(userId);
        payDetails.setPlatform("6");
        payDetails.setOrderNo(order.getOrderNo());
        payDetails.setAmount(order.getActualPrice());
        payDetails.setBusinessType(1);
        payDetails.setState(1);
        payDetails.setPayTime(order.getPayTime());
        payDetails.setCreateTime(LocalDateTime.now());
        payDetails.setRelationId(order.getId());
        payDetails.setExtend(String.valueOf(order.getShopId()));
        payDetailsMapper.insert(payDetails);
        UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
        userWalletTransaction.setUserId(order.getUserId());
        userWalletTransaction.setTransactionType(2);
        userWalletTransaction.setDirection(2);
        userWalletTransaction.setStatus(2);
        userWalletTransaction.setBizType(2);
        userWalletTransaction.setBizId(order.getId());
        userWalletTransaction.setTitle("支付订单");
        userWalletTransaction.setDescription("余额支付订单: " + order.getOrderNo());
        userWalletTransaction.setType(1);
        userWalletTransaction.setAmount(order.getActualPrice());
        userWalletTransactionMapper.insert(userWalletTransaction);
        Messages messageInfo = new Messages();
        messageInfo.setUserId(user.getUserId());
        messageInfo.setUserName(user.getUserName());
        messageInfo.setTitle("订单通知");
        messageInfo.setContent("您已成功下单");
        messageInfo.setType(2);
        messageInfo.setIsRead(0);
        messageInfo.setCreateTime(LocalDateTime.now());
        messageInfo.setDataId(carOrder.getId());
        messagesMapper.insert(messageInfo);
        CarShop carShop = carShopMapper.selectById(order.getShopId());
        if (carShop != null) {
            UserEntity userEntity = userMapper.selectById(carShop.getUserId());
            if (userEntity != null) {
                Messages messageInfos = new Messages();
                messageInfos.setUserId(userEntity.getUserId());
                messageInfos.setUserName(userEntity.getUserName());
                messageInfos.setTitle("下单通知");
                messageInfos.setContent("您有客户已经下单，请及时查看");
                messageInfos.setType(2);
                messageInfos.setIsRead(0);
                messageInfos.setCreateTime(LocalDateTime.now());
                messageInfos.setDataId(carOrder.getId());
                messagesMapper.insert(messageInfos);
                if (userEntity.getMaOpenId() != null) {
                    List<String> msgList = new ArrayList<>();
                    msgList.add("下单通知");
                    msgList.add("您有客户已经下单，请及时查看");
                    SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
                    SenInfoCheckUtil.sendMsg(userEntity.getMaOpenId(), one.getParamValue(), msgList, 3);
                }
                if (userEntity.getClientid() != null) {
                    userService.pushToSingle("下单通知", "您有客户已经下单，请及时查看", userEntity.getClientid());
                }
            }
        }
        return Result.success();
    }

    @Override
    public Result cancelOrder(CarOrder carOrder, Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            log.error("用户信息不存在, 用户id: {}", userId);
            return Result.failed("用户信息不存在，请重新登录！");
        }
        LocalDateTime now = LocalDateTime.now();
        CarOrder order = orderService.getById(carOrder.getId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (!order.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        if (order.getOrderStatus() != 1 && order.getOrderStatus() != 2) {
            return Result.failed("订单状态异常！");
        }
        if (order.getOrderStatus() == 1) {
            order.setOrderStatus(7);
            order.setUpdateTime(LocalDateTime.now());
            orderService.updateById(order);
            return Result.success("订单已取消！");
        } else if (order.getOrderStatus() == 2) {
            // 如果取车时间在当前时间之前，扣除违约金
            if (order.getTakeTime().isBefore(now)) {
                // 违约金百分比
                String penalty = sysConfigDao.selectById(95).getParamValue();
                BigDecimal penaltyPrice = order.getDepositPrice().multiply(new BigDecimal(penalty));
                BigDecimal finalPrice = order.getActualPrice().subtract(penaltyPrice);
                if (order.getPayType() == 1 || order.getPayType() == 2 || order.getPayType() == 3) {
                    boolean refund = wxService.refund(order.getOrderNo(), finalPrice);
                    if (!refund) {
                        return Result.failed("微信退款失败！");
                    }
                } else if (order.getPayType() == 4 || order.getPayType() == 5) {
                    boolean refund = aliPayService.aliRefund(order.getOrderNo(), finalPrice);
                    if (!refund) {
                        return Result.failed("支付宝退款失败！");
                    }
                } else {
                    UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                            .eq(UserWallet::getUserId, order.getUserId()));
                    if (userWallet == null) {
                        userWallet = new UserWallet();
                        userWallet.setUserId(order.getUserId());
                        userWallet.setAmount(BigDecimal.ZERO);
                        userWallet.setShopAmount(BigDecimal.ZERO);
                        userWallet.setCreateTime(LocalDateTime.now());
                        userWalletMapper.insert(userWallet);
                    }
                    userWalletMapper.incr(order.getUserId(), finalPrice);
                }
                UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                userWalletTransaction.setUserId(order.getUserId());
                userWalletTransaction.setTransactionType(3);
                userWalletTransaction.setDirection(1);
                userWalletTransaction.setStatus(2);
                userWalletTransaction.setBizType(5);
                userWalletTransaction.setBizId(order.getId());
                userWalletTransaction.setTitle("取消订单退款");
                userWalletTransaction.setDescription("取消订单退款: " + order.getOrderNo());
                userWalletTransaction.setType(1);
                userWalletTransaction.setAmount(finalPrice);
                userWalletTransactionMapper.insert(userWalletTransaction);
            } else {
                if (order.getPayType() == 1 || order.getPayType() == 2 || order.getPayType() == 3) {
                    boolean refund = wxService.refund(order.getOrderNo(), order.getActualPrice());
                    if (!refund) {
                        return Result.failed("微信退款失败！");
                    }
                } else if (order.getPayType() == 4 || order.getPayType() == 5) {
                    boolean refund = aliPayService.aliRefund(order.getOrderNo(), order.getActualPrice());
                    if (!refund) {
                        return Result.failed("支付宝退款失败！");
                    }
                } else {
                    UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                            .eq(UserWallet::getUserId, order.getUserId()));
                    if (userWallet == null) {
                        userWallet = new UserWallet();
                        userWallet.setUserId(order.getUserId());
                        userWallet.setAmount(BigDecimal.ZERO);
                        userWallet.setShopAmount(BigDecimal.ZERO);
                        userWallet.setCreateTime(LocalDateTime.now());
                        userWalletMapper.insert(userWallet);
                    }
                    userWalletMapper.incr(order.getUserId(), order.getActualPrice());
                }
                if (order.getCouponId() != null) {
                    UserCoupon userCoupon = userCouponMapper.selectOne(new LambdaQueryWrapper<UserCoupon>()
                            .eq(UserCoupon::getCouponId, order.getCouponId()));
                    if (userCoupon != null) {
                        if (userCoupon.getStatus() == 1) {
                            userCoupon.setStatus(0);
                            userCouponMapper.updateById(userCoupon);
                        }
                    }
                }
                UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                userWalletTransaction.setUserId(order.getUserId());
                userWalletTransaction.setTransactionType(3);
                userWalletTransaction.setDirection(1);
                userWalletTransaction.setStatus(2);
                userWalletTransaction.setBizType(5);
                userWalletTransaction.setBizId(order.getId());
                userWalletTransaction.setTitle("取消订单退款");
                userWalletTransaction.setDescription("取消订单退款: " + order.getOrderNo());
                userWalletTransaction.setType(1);
                userWalletTransaction.setAmount(order.getActualPrice());
                userWalletTransactionMapper.insert(userWalletTransaction);
            }
            order.setOrderStatus(7);
            order.setUpdateTime(LocalDateTime.now());
            if (orderService.updateById(order)) {
                PayDetails payDetails = payDetailsMapper.selectByOrderNo(order.getOrderNo());
                if (payDetails != null) {
                    payDetails.setState(3);
                    payDetailsMapper.updateById(payDetails);
                }
                Messages messageInfo = new Messages();
                messageInfo.setUserId(user.getUserId());
                messageInfo.setUserName(user.getUserName());
                messageInfo.setTitle("取消订单通知");
                messageInfo.setContent("您已成功取消订单");
                messageInfo.setType(2);
                messageInfo.setIsRead(0);
                messageInfo.setCreateTime(LocalDateTime.now());
                messageInfo.setDataId(carOrder.getId());
                messagesMapper.insert(messageInfo);
                CarShop carShop = carShopMapper.selectById(order.getShopId());
                if (carShop != null) {
                    UserEntity userEntity = userMapper.selectById(carShop.getUserId());
                    if (userEntity != null) {
                        Messages messageInfos = new Messages();
                        messageInfos.setUserId(userEntity.getUserId());
                        messageInfos.setUserName(userEntity.getUserName());
                        messageInfos.setTitle("客户取消订单通知");
                        messageInfos.setContent("您有客户取消了订单，请查看");
                        messageInfos.setType(2);
                        messageInfos.setIsRead(0);
                        messageInfos.setCreateTime(LocalDateTime.now());
                        messageInfos.setDataId(carOrder.getId());
                        messagesMapper.insert(messageInfos);
                        if (userEntity.getMaOpenId() != null) {
                            List<String> msgList = new ArrayList<>();
                            msgList.add("客户取消订单通知");
                            msgList.add("您有客户取消了订单，请查看");
                            SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
                            SenInfoCheckUtil.sendMsg(userEntity.getMaOpenId(), one.getParamValue(), msgList, 3);
                        }
                        if (userEntity.getClientid() != null) {
                            userService.pushToSingle("客户取消订单通知", "您有客户取消了订单，请查看", userEntity.getClientid());
                        }
                    }
                }
            }
            return Result.success();
        } else {
            log.error("订单状态异常，不能取消，订单id: {}", carOrder.getId());
            return Result.failed("当前订单状态不能取消！");
        }
    }

    @Override
    public Result confirmPickup(CarOrder carOrder, Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            log.error("用户信息不存在, 用户id: {}", userId);
            return Result.failed("用户信息不存在，请重新登录！");
        }
        CarOrder order = orderService.getById(carOrder.getId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (!order.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        if (order.getOrderStatus() != 2) {
            log.error("订单状态异常，不能确认取车，订单id: {}", carOrder.getId());
            return Result.failed("当前订单状态不能确认取车！");
        }
        order.setOrderStatus(3);
        order.setTakeTime(LocalDateTime.now());
        CarInformation carInformation = carInformationService.getById(order.getCarInfoId());
        if (carInformation == null) {
            log.error("车辆信息不存在，订单id: {}", carOrder.getId());
            return Result.failed("车辆信息不存在！");
        }
        if (carInformation.getStatus() != 1) {
            log.error("车辆租赁状态异常，暂不能取车，订单id: {}", carOrder.getId());
            return Result.failed("车辆租赁状态异常，暂不能取车");
        }
        CarVerifySheet carVerifySheet = carVerifySheetMapper.selectOne(new LambdaQueryWrapper<CarVerifySheet>()
                .eq(CarVerifySheet::getOrderId, order.getId())
                .eq(CarVerifySheet::getType, 1));
        if (carVerifySheet == null) {
            log.error("车辆取车验车单不存在，订单id: {}", carOrder.getId());
            return Result.failed("请等待商家上传取车验车单，再来取车");
        }
        if (orderService.updateById(order)) {
            carInformation.setStatus(3);
            carInformationService.updateById(carInformation);
            Messages messageInfos = new Messages();
            messageInfos.setUserId(user.getUserId());
            messageInfos.setUserName(user.getUserName());
            messageInfos.setTitle("取车通知");
            messageInfos.setContent("您已经取车了");
            messageInfos.setType(2);
            messageInfos.setIsRead(0);
            messageInfos.setCreateTime(LocalDateTime.now());
            messageInfos.setDataId(carOrder.getId());
            messagesMapper.insert(messageInfos);
            CarShop carShop = carShopMapper.selectById(order.getShopId());
            if (carShop != null) {
                UserEntity userEntity = userMapper.selectById(carShop.getUserId());
                if (userEntity != null) {
                    Messages messageInfo = new Messages();
                    messageInfo.setUserId(userEntity.getUserId());
                    messageInfo.setUserName(userEntity.getUserName());
                    messageInfo.setTitle("取车通知");
                    messageInfo.setContent("您的客户已经取车了");
                    messageInfo.setType(2);
                    messageInfo.setIsRead(0);
                    messageInfo.setCreateTime(LocalDateTime.now());
                    messageInfo.setDataId(carOrder.getId());
                    messagesMapper.insert(messageInfo);
                }
            }
            return Result.success();
        }
        return Result.failed();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result confirmReturn(CarOrder carOrder, Long userId) {
        UserEntity user = userMapper.selectById(userId);
        if (Objects.isNull(user)) {
            log.error("用户信息不存在, 用户id: {}", userId);
            return Result.failed("用户信息不存在，请重新登录！");
        }
        LocalDateTime now = LocalDateTime.now();
        CarOrder order = orderService.getById(carOrder.getId());
        if (Objects.isNull(order)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (!order.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        if (order.getOrderStatus() != 3) {
            log.error("订单状态异常，不能确认还车，订单id: {}", carOrder.getId());
            return Result.failed("当前订单状态不能确认还车！");
        }
        CarInformation carInformation = carInformationService.getById(order.getCarInfoId());
        if (carInformation == null) {
            log.error("车辆信息不存在，订单id: {}", carOrder.getId());
            return Result.failed("车辆信息不存在！");
        }
        if (carInformation.getStatus() != 3) {
            log.error("车辆租赁状态异常，暂不能还车，订单id: {}", carOrder.getId());
            return Result.failed("车辆租赁状态异常，暂不能还车");
        }
        CarVerifySheet carVerifySheet = carVerifySheetMapper.selectOne(new LambdaQueryWrapper<CarVerifySheet>()
                .eq(CarVerifySheet::getOrderId, order.getId())
                .eq(CarVerifySheet::getType, 2));
        if (carVerifySheet == null) {
            log.error("车辆还车验车单不存在，订单id: {}", carOrder.getId());
            return Result.failed("请等待商家上传还车验车单，再来还车");
        }
        CarShop carShop = carShopMapper.selectById(order.getShopId());
        if (carShop == null) {
            return Result.failed("您要还车的商家不存在，请联系管理员！");
        }
        // 扣除的押金百分比
        BigDecimal returnDeductionPrice = new BigDecimal(sysConfigDao.queryByKey("overdue_return_deduction").getParamValue());
        // 最后算出扣除押金的金额
        BigDecimal overdueDeductionPrice = BigDecimal.ZERO;
        // 最终实际给用户退的费用
        BigDecimal finalPrice = BigDecimal.ZERO;
        // 用户违章金额
        BigDecimal fineAmount = BigDecimal.ZERO;
        // 用户罚的金额的总和
        BigDecimal totalFineAmount = BigDecimal.ZERO;
        // 商家真实获得的费用
        BigDecimal shopMoney = BigDecimal.ZERO;
        // 平台抽取商家的佣金比例，如果是0的话 就不分
        String rateStr = sysConfigDao.queryByKey("shop_rate").getParamValue();
        // 商家佣金比例
        BigDecimal commissionRate = new BigDecimal(carShop.getShopCommission()).compareTo(BigDecimal.ZERO) > 0 ? new BigDecimal(carShop.getShopCommission()) : new BigDecimal(rateStr);
//        // 用户总押金 = 车辆押金 + 违章押金
//        BigDecimal deposit = order.getDepositPrice().add(order.getViolationRuleDepositPrice());
        // 平台获得的佣金
        BigDecimal platformCommission = BigDecimal.ZERO;
        UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userId));
        if (userWallet == null) {
            userWallet = new UserWallet();
            userWallet.setUserId(order.getUserId());
            userWallet.setAmount(BigDecimal.ZERO);
            userWallet.setShopAmount(BigDecimal.ZERO);
            userWallet.setCreateTime(LocalDateTime.now());
            userWalletMapper.insert(userWallet);
        }
        // 处理续租
        List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                .eq(RenewInfo::getOrderId, carOrder.getId())
                .orderByDesc(RenewInfo::getCreateTime));
        if (CollectionUtils.isNotEmpty(renewInfoList)) {
            BigDecimal sum = renewInfoList.stream()
                    .map(RenewInfo::getRenewPrice)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            shopMoney = shopMoney.add(sum);
        }
        // 处理改签
        List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                .eq(ModifyLease::getOrderId, carOrder.getId()));
        if (CollectionUtils.isNotEmpty(modifyLeaseList)) {
            BigDecimal leaseMoney = modifyLeaseList.stream()
                    .map(ModifyLease::getActualMoney)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            shopMoney = shopMoney.add(leaseMoney);
        }
        LocalDateTime backTime = null;
        if (CollectionUtils.isNotEmpty(renewInfoList)) {
            backTime = renewInfoList.get(0).getBackTime();
        } else if (CollectionUtils.isNotEmpty(modifyLeaseList)) {
            backTime = modifyLeaseList.get(0).getLeaseBackTime();
        } else {
            backTime = order.getBackTime();
        }
        boolean isOverdue = backTime != null && backTime.isBefore(now);
        if (isOverdue) {
            // 计算出逾期扣除的押金
            overdueDeductionPrice = order.getDepositPrice().multiply(returnDeductionPrice);
            // 如果有违章罚金，则扣除
            if (order.getFineAmount().compareTo(BigDecimal.ZERO) > 0) {
                fineAmount = order.getViolationRuleDepositPrice().subtract(order.getFineAmount());
                // 如果违章罚金扣除完为0，则只退押金-逾期扣除的押金
                if (fineAmount.compareTo(BigDecimal.ZERO) <= 0) {
                    // 计算出用户最终获得的金额 = 押金 - 逾期扣除押金
                    finalPrice = order.getDepositPrice().subtract(overdueDeductionPrice);
                }else {
                    finalPrice = order.getDepositPrice().subtract(overdueDeductionPrice).add(fineAmount);
                }
            } else {
                // 计算出用户最终获得的金额 = 押金 - 逾期扣除押金 + 违章扣除的金额
                finalPrice = order.getDepositPrice().subtract(overdueDeductionPrice).add(order.getViolationRuleDepositPrice());
            }
            if (totalFineAmount.compareTo(order.getViolationRuleDepositPrice()) >= 0){
                totalFineAmount = order.getViolationRuleDepositPrice();
            }else {
            // 总扣除的金额
            totalFineAmount = overdueDeductionPrice.add(order.getFineAmount());
            }
            // 商家获得的金额
            shopMoney = order.getPrice().add(shopMoney);
            // 平台抽取佣金
            if (commissionRate.compareTo(BigDecimal.ZERO) > 0) {
                platformCommission = shopMoney.subtract(shopMoney.multiply(commissionRate));
            }
            // 商家实际获得金额
            shopMoney = shopMoney.subtract(platformCommission).add(totalFineAmount);
            // 如果用户有一二级邀请人的话，给一二级邀请人分佣
            setCommission(user, order, platformCommission);
            // 如果未超时，则看是否有违章罚金
        } else {
            // 如果有违章罚金，则扣除
            if (order.getFineAmount().compareTo(BigDecimal.ZERO) > 0) {
                fineAmount = order.getViolationRuleDepositPrice().subtract(order.getFineAmount());
                if (fineAmount.compareTo(BigDecimal.ZERO) <= 0) {
                    // 计算出用户最终获得的金额 = 押金 - 违章扣除的金额
                    finalPrice = order.getDepositPrice();
                }else {
                    finalPrice = order.getDepositPrice().add(fineAmount);
                }
            } else {
                // 计算出用户最终获得的金额 = 押金 + 违章押金金额
                finalPrice = order.getDepositPrice().add(order.getViolationRuleDepositPrice());
            }
            // 总扣除的金额
            totalFineAmount = order.getFineAmount();
            if (totalFineAmount.compareTo(order.getViolationRuleDepositPrice()) >= 0){
                totalFineAmount = order.getViolationRuleDepositPrice();
            }else {
                // 总扣除的金额
                totalFineAmount = overdueDeductionPrice.add(order.getFineAmount());
            }
            // 商家获得的金额
            shopMoney = order.getPrice().add(shopMoney);
            // 平台抽取佣金
            if (commissionRate.compareTo(BigDecimal.ZERO) > 0) {
                platformCommission = shopMoney.subtract(shopMoney.multiply(commissionRate));
            }
            // 商家实际获得金额
            shopMoney = shopMoney.subtract(platformCommission).add(totalFineAmount);
            // 如果用户有一二级邀请人的话，给一二级邀请人分佣
            setCommission(user, order, platformCommission);
        }
        order.setOrderStatus(4);
        order.setPlatformCommission(order.getPlatformCommission());
        if (orderService.updateById(order)) {
            if (order.getPayType() == 1 || order.getPayType() == 2 || order.getPayType() == 3) {
                boolean refund = wxService.refund(order.getOrderNo(), finalPrice);
                if (!refund) {
                    return Result.failed("微信退款失败！");
                }
            } else if (order.getPayType() == 4 || order.getPayType() == 5) {
                boolean refund = aliPayService.aliRefund(order.getOrderNo(), finalPrice);
                if (!refund) {
                    return Result.failed("支付宝退款失败！");
                }
            } else {
                userWalletMapper.incr(userId, finalPrice);
            }
            UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
            userWalletTransaction.setUserId(order.getUserId());
            userWalletTransaction.setTransactionType(3);
            userWalletTransaction.setDirection(1);
            userWalletTransaction.setStatus(2);
            userWalletTransaction.setBizType(5);
            userWalletTransaction.setBizId(order.getId());
            userWalletTransaction.setTitle("完成订单退款");
            userWalletTransaction.setDescription("已还车，退款订单: " + order.getOrderNo());
            userWalletTransaction.setType(1);
            userWalletTransaction.setAmount(finalPrice);
            userWalletTransactionMapper.insert(userWalletTransaction);
            Integer points = Integer.valueOf(sysConfigDao.queryByKey("points_per_completed_order").getParamValue());
            user.setPoints(user.getPoints() + points);
            int result = userMapper.updateById(user);
            if (result > 0) {
                carInformation.setStatus(1);
                carInformationService.updateById(carInformation);
                PointRecords pointRecords = new PointRecords();
                pointRecords.setUserId(user.getUserId());
                pointRecords.setPointsAmount(points);
                pointRecords.setPointDescription("完成订单");
                pointRecords.setPointsType(1);
                pointRecords.setCreateTime(LocalDateTime.now());
                pointRecordsMapper.insert(pointRecords);
                Messages messageInfos = new Messages();
                messageInfos.setUserId(user.getUserId());
                messageInfos.setUserName(user.getUserName());
                messageInfos.setTitle("还车通知");
                messageInfos.setContent("您已经还车了");
                messageInfos.setType(2);
                messageInfos.setIsRead(0);
                messageInfos.setCreateTime(LocalDateTime.now());
                messageInfos.setDataId(carOrder.getId());
                messagesMapper.insert(messageInfos);
                UserEntity userEntity = userMapper.selectById(carShop.getUserId());
                if (userEntity != null) {
                    UserWallet userWallets = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                            .eq(UserWallet::getUserId, userEntity.getUserId()));
                    if (userWallets == null) {
                        userWallets = new UserWallet();
                        userWallets.setUserId(userEntity.getUserId());
                        userWallets.setAmount(BigDecimal.ZERO);
                        userWallets.setShopAmount(shopMoney);
                        userWallets.setCreateTime(LocalDateTime.now());
                        userWalletMapper.insert(userWallets);
                    } else {
                        userWallets.setShopAmount(userWallets.getShopAmount().add(shopMoney));
                        userWalletMapper.updateById(userWallets);
                    }
                    UserWalletTransaction userWalletTransaction1 = new UserWalletTransaction();
                    userWalletTransaction1.setUserId(userEntity.getUserId());
                    userWalletTransaction1.setTransactionType(7);
                    userWalletTransaction1.setDirection(1);
                    userWalletTransaction1.setStatus(2);
                    userWalletTransaction1.setBizType(9);
                    userWalletTransaction1.setBizId(order.getId());
                    userWalletTransaction1.setTitle("客户完成订单");
                    userWalletTransaction1.setDescription("客户已还车，获得的费用: " + shopMoney);
                    userWalletTransaction1.setType(2);
                    userWalletTransaction1.setAmount(shopMoney);
                    userWalletTransactionMapper.insert(userWalletTransaction1);
                    CarShopIncomeDetail carShopIncomeDetail = new CarShopIncomeDetail();
                    carShopIncomeDetail.setShopId(carShop.getId());
                    carShopIncomeDetail.setTitle("客户完成订单");
                    carShopIncomeDetail.setAmount(shopMoney);
                    carShopIncomeDetail.setOrderNo(order.getOrderNo());
                    carShopIncomeDetail.setCreateTime(LocalDateTime.now());
                    carShopIncomeDetail.setOpt(1);
                    carShopIncomeDetailMapper.insert(carShopIncomeDetail);
                    Messages messageInfo = new Messages();
                    messageInfo.setUserId(userEntity.getUserId());
                    messageInfo.setUserName(userEntity.getUserName());
                    messageInfo.setTitle("还车通知");
                    messageInfo.setContent("您的客户已经还车了");
                    messageInfo.setType(2);
                    messageInfo.setIsRead(0);
                    messageInfo.setCreateTime(LocalDateTime.now());
                    messageInfo.setDataId(carOrder.getId());
                    messagesMapper.insert(messageInfo);
                    return Result.success();
                }
            } else {
                return Result.failed("用户积分增加失败！");
            }
        }
        return Result.failed("操作失败！");
    }

    private void setCommission(UserEntity userEntity, CarOrder carOrder, BigDecimal platformCommission) {
        BigDecimal oneCommission = BigDecimal.ZERO;
        BigDecimal twoCommission = BigDecimal.ZERO;
        if (userEntity.getSuperiorInvitationCode() != null) {
            UserEntity superior = userMapper.selectOne(new QueryWrapper<UserEntity>()
                    .eq("invitation_code", userEntity.getSuperiorInvitationCode()));
            if (superior != null) {
                if (superior.getDivideScale() != null) {
                    oneCommission = new BigDecimal(superior.getDivideScale()).multiply(platformCommission).setScale(2, RoundingMode.HALF_UP);
                    UserWallet userWallet = userWalletMapper.selectOne(new QueryWrapper<UserWallet>()
                            .eq("user_id", superior.getUserId()));
                    if (userWallet == null) {
                        userWallet = new UserWallet();
                        userWallet.setAmount(oneCommission);
                        userWallet.setShopAmount(BigDecimal.ZERO);
                        userWallet.setUserId(superior.getUserId());
                        userWallet.setCreateTime(LocalDateTime.now());
                        userWalletMapper.insert(userWallet);
                    } else {
                        userWallet.setAmount(userWallet.getAmount().add(oneCommission));
                        userWalletMapper.updateById(userWallet);
                    }
                    //添加用户邀请人钱包详情
                    UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
                    userMoneyDetails.setMoney(oneCommission);
                    userMoneyDetails.setUserLevel(1);
                    userMoneyDetails.setRelationId(userEntity.getUserId());
                    userMoneyDetails.setUserId(superior.getUserId());
                    userMoneyDetails.setType(1);
                    userMoneyDetails.setClassify(3);
                    userMoneyDetails.setState(2);
                    userMoneyDetails.setTitle("一级用户订单:" + carOrder.getOrderNo());
                    userMoneyDetails.setContent("订单号:" + carOrder.getOrderNo() + ", 获得一级佣金金额:" + oneCommission);
                    userMoneyDetails.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                    userMoneyDetailsMapper.insert(userMoneyDetails);
                    UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                    userWalletTransaction.setUserId(superior.getUserId());
                    userWalletTransaction.setTransactionType(4);
                    userWalletTransaction.setDirection(1);
                    userWalletTransaction.setStatus(2);
                    userWalletTransaction.setBizType(4);
                    userWalletTransaction.setBizId(carOrder.getId());
                    userWalletTransaction.setTitle("一级用户订单:" + carOrder.getOrderNo());
                    userWalletTransaction.setDescription("订单号:" + carOrder.getOrderNo() + ", 获得一级佣金金额:" + oneCommission);
                    userWalletTransaction.setType(1);
                    userWalletTransaction.setAmount(oneCommission);
                    userWalletTransactionMapper.insert(userWalletTransaction);
                    if (superior.getClientid() != null) {
                        //app端用户消息推送
                        userService.pushToSingle("订单分成", "订单号:" + carOrder.getOrderNo() + "金额:" + oneCommission, superior.getClientid());
                    }
                }
                if (userEntity.getInviterInviterCode() != null) {
                    UserEntity inviterUser = userMapper.selectOne(new QueryWrapper<UserEntity>()
                            .eq("invitation_code", userEntity.getInviterInviterCode()));
                    if (inviterUser.getDivideTwoScale() != null) {
                        twoCommission = new BigDecimal(inviterUser.getDivideTwoScale()).multiply(platformCommission).setScale(2, RoundingMode.HALF_UP);
                        UserWallet userWallet = userWalletMapper.selectOne(new QueryWrapper<UserWallet>()
                                .eq("user_id", inviterUser.getUserId()));
                        if (userWallet == null) {
                            userWallet = new UserWallet();
                            userWallet.setAmount(twoCommission);
                            userWallet.setShopAmount(BigDecimal.ZERO);
                            userWallet.setUserId(inviterUser.getUserId());
                            userWallet.setCreateTime(LocalDateTime.now());
                            userWalletMapper.insert(userWallet);
                        } else {
                            userWallet.setAmount(userWallet.getAmount().add(twoCommission));
                            userWalletMapper.updateById(userWallet);
                        }
                        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
                        userMoneyDetails.setMoney(twoCommission);
                        userMoneyDetails.setRelationId(userEntity.getUserId());
                        userMoneyDetails.setUserId(inviterUser.getUserId());
                        userMoneyDetails.setUserLevel(2);
                        userMoneyDetails.setType(1);
                        userMoneyDetails.setState(2);
                        userMoneyDetails.setClassify(3);
                        userMoneyDetails.setTitle("二级用户订单:" + carOrder.getOrderNo());
                        userMoneyDetails.setContent("订单号:" + carOrder.getOrderNo() + ", 获得二级佣金金额:" + twoCommission);
                        userMoneyDetails.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                        userMoneyDetailsMapper.insert(userMoneyDetails);
                        UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                        userWalletTransaction.setUserId(inviterUser.getUserId());
                        userWalletTransaction.setTransactionType(4);
                        userWalletTransaction.setDirection(1);
                        userWalletTransaction.setStatus(2);
                        userWalletTransaction.setBizType(4);
                        userWalletTransaction.setBizId(carOrder.getId());
                        userWalletTransaction.setTitle("二级用户订单:" + carOrder.getOrderNo());
                        userWalletTransaction.setDescription("订单号:" + carOrder.getOrderNo() + ", 获得二级佣金金额:" + twoCommission);
                        userWalletTransaction.setType(1);
                        userWalletTransaction.setAmount(twoCommission);
                        userWalletTransactionMapper.insert(userWalletTransaction);
                        if (inviterUser.getClientid() != null) {
                            //app端用户消息推送
                            userService.pushToSingle("订单分成", "订单号:" + carOrder.getOrderNo() + "金额:" + twoCommission, inviterUser.getClientid());
                        }
                    }
                }
            }
        }
        carOrder.setPlatformCommission(platformCommission.subtract(oneCommission).subtract(twoCommission));
    }


    @Override
    public IPage<PointRecords> integralRecord(PointRecords pointRecords, Long userId) {
        IPage<PointRecords> initPage = PageUtil.initPage(pointRecords.getPage(), pointRecords.getLimit());
        return pointRecordsMapper.selectPage(initPage, new QueryWrapper<PointRecords>().eq("user_id", userId)
                .orderByDesc("create_time"));
    }

    @Override
    public Result uploadContract(CarOrder carOrder, Long userId) {
        UserEntity userEntity = userMapper.selectById(userId);
        if (Objects.isNull(userEntity)) {
            return Result.failed("用户不存在，请重新登录");
        }
        CarShop carShop = carShopMapper.selectById(carOrder.getShopId());
        if (!carShop.getUserId().equals(userId)) {
            return Result.failed("用户没有权限");
        }
        CarOrder carOrder1 = orderService.getById(carOrder.getId());
        if (Objects.isNull(carOrder1)) {
            log.error("订单信息不存在, 订单id: {}", carOrder.getId());
            return Result.failed("订单信息不存在！");
        }
        if (carOrder1.getOrderStatus() != 2) {
            return Result.failed("订单状态异常，暂不能上传合同！");
        }
        if (carOrder.getContractUrl() == null) {
            return Result.failed("请上传合同！");
        }
        carOrder.setContractUrl(carOrder.getContractUrl());
        orderService.updateById(carOrder);
        return Result.success();
    }

    private long countOrderNum(List<CarOrder> orderList, Integer code) {
        return orderList.stream()
                .filter(item -> Objects.equals(item.getOrderStatus(), code))
                .count();
    }

    @Transactional(rollbackFor = Exception.class)
    public void couponHandler(Long couponId, Long userId, BigDecimal leasePrice) {
        UserCoupon couponUser = userCouponMapper.selectById(couponId);
        if (Objects.isNull(couponUser)) {
            throw new SqxException("用户优惠券信息不存在"); // 优惠券信息不存在
        }
        Coupon coupon1 = iCouponService.getById(couponUser.getCouponId());
        if (Objects.isNull(coupon1)) {
            throw new SqxException("优惠券信息不存在");
        }

        if (!Objects.equals(UserCouponStatus.ENABLED.getCode(), couponUser.getStatus())) {
            throw new SqxException("优惠券不可用"); // 优惠券不可用
        }

        // 优惠券最小金额是否大于租车费用
        if (couponUser.getMinAmount().compareTo(leasePrice) > 0) {
            throw new SqxException("未达到优惠券最低使用金额，不能使用此优惠券"); // 未达到优惠券最低使用金额，不能使用此优惠券
        }

        // 更新用户优惠券状态为已使用
        UpdateWrapper<UserCoupon> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserCoupon::getId, couponId)
                .eq(UserCoupon::getUserId, userId)
                .set(UserCoupon::getStatus, UserCouponStatus.USED.getCode());
        iUserCouponService.update(new UserCoupon(), updateWrapper);
    }

    @Override
    public Result refundInfo(Long orderId, Long userId) {
        if (orderId == null) {
            return Result.failed("订单id不能为空");
        }
        CarOrder order = orderService.getById(orderId);
        if (order == null) {
            return Result.failed("订单不存在");
        }
        if (!Objects.equals(order.getUserId(), userId)) {
            return Result.failed("无权查看此订单退款信息");
        }
        UserWalletTransaction tx = userWalletTransactionMapper.selectOne(new LambdaQueryWrapper<UserWalletTransaction>()
                .eq(UserWalletTransaction::getBizId, orderId)
                .eq(UserWalletTransaction::getUserId, userId)
                .eq(UserWalletTransaction::getTransactionType, 3)
                .orderByDesc(UserWalletTransaction::getId)
                .last("limit 1"));
        if (tx == null) {
            // 已取消但暂无流水：返回空对象，前端显示处理中
            Map<String, Object> pending = new HashMap<>();
            pending.put("orderId", orderId);
            pending.put("orderStatus", order.getOrderStatus());
            pending.put("actualPrice", order.getActualPrice());
            pending.put("status", 0);
            return Result.success(pending);
        }
        return Result.success(tx);
    }
}
