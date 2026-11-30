package com.sqx.app.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.base.utils.SenInfoCheckUtil;
import com.sqx.app.order.domain.bo.OrderInfoBo;
import com.sqx.app.order.domain.bo.OrderPageBo;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.ModifyLease;
import com.sqx.app.order.domain.entity.RenewInfo;
import com.sqx.app.order.domain.vo.OrderInfoVo;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.order.mapper.ModifyLeaseMapper;
import com.sqx.app.order.mapper.RenewInfoMapper;
import com.sqx.app.order.service.ICarOrderService;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Administrator
 * @description 针对表【car_order(订单)】的数据库操作Service实现
 * @createDate 2024-09-14 14:42:10
 */
@Service
public class CarOrderServiceImpl extends ServiceImpl<CarOrderMapper, CarOrder>
        implements ICarOrderService {
    @Resource
    private CarOrderMapper carOrderMapper;

    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Resource
    private UserWalletTransactionMapper userWalletTransactionMapper;

    @Resource
    private MessagesMapper messagesMapper;

    @Resource
    private UserService userService;

    @Resource
    private CarShopMapper carShopMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private ModifyLeaseMapper modifyLeaseMapper;

    @Resource
    private RenewInfoMapper renewInfoMapper;


    @Override
    public IPage<OrderInfoVo> getPage(Page<CarOrder> initPage, OrderPageBo orderPageBo) {
        return carOrderMapper.getPage(initPage, orderPageBo);
    }

    @Override
    public IPage<OrderInfoVo> getPages(Page<CarOrder> initPage, OrderPageBo orderPageBo) {
        return carOrderMapper.getPages(initPage, orderPageBo);
    }

    @Override
    public OrderInfoVo getInfo(OrderInfoBo orderInfoBo) {
        return carOrderMapper.getInfo(orderInfoBo);
    }

    @Override
    public void payOrder(String orderNo) {
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(orderNo);
        if (payDetails != null) {
            CarOrder order = carOrderMapper.selectOne(new LambdaQueryWrapper<CarOrder>()
                    .eq(CarOrder::getOrderNo, orderNo)
                    .eq(CarOrder::getUserId, payDetails.getUserId()));
            if (order != null) {
                order.setPayTime(payDetails.getPayTime());
                order.setPayType(Integer.valueOf(payDetails.getPlatform()));
                order.setOrderStatus(2);
                order.setOrderIsPay(1);
                int result = carOrderMapper.updateById(order);
                if (result > 0) {
                    UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                    userWalletTransaction.setUserId(order.getUserId());
                    userWalletTransaction.setTransactionType(2);
                    userWalletTransaction.setDirection(2);
                    userWalletTransaction.setStatus(2);
                    userWalletTransaction.setBizType(2);
                    userWalletTransaction.setBizId(order.getId());
                    userWalletTransaction.setTitle("支付订单");
                    userWalletTransaction.setDescription("您已支付订单: " + order.getOrderNo());
                    userWalletTransaction.setType(1);
                    userWalletTransaction.setAmount(order.getActualPrice());
                    userWalletTransactionMapper.insert(userWalletTransaction);
                    UserEntity user = userMapper.selectById(payDetails.getUserId());
                    Messages messageInfo = new Messages();
                    messageInfo.setUserId(user.getUserId());
                    messageInfo.setUserName(user.getUserName());
                    messageInfo.setTitle("订单通知");
                    messageInfo.setContent("您已成功下单");
                    messageInfo.setType(2);
                    messageInfo.setIsRead(0);
                    messageInfo.setCreateTime(LocalDateTime.now());
                    messageInfo.setDataId(order.getId());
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
                            messageInfos.setDataId(order.getId());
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
                }
            }
        }
    }

    @Override
    public void payModifyOrder(String orderNo) {
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(orderNo);
        if (payDetails != null) {
            ModifyLease order = modifyLeaseMapper.selectOne(new LambdaQueryWrapper<ModifyLease>()
                    .eq(ModifyLease::getLeaseOrderSn, orderNo));
            if (order != null) {
                CarOrder carOrder = carOrderMapper.selectById(order.getOrderId());
                order.setLeaseIsPay(1);
                order.setLeasePayType(Integer.valueOf(payDetails.getPlatform()));
                order.setLeasePayTime(payDetails.getPayTime());
                int result = modifyLeaseMapper.updateById(order);
                if (result > 0) {
                    UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                    userWalletTransaction.setUserId(payDetails.getUserId());
                    userWalletTransaction.setTransactionType(2);
                    userWalletTransaction.setDirection(2);
                    userWalletTransaction.setStatus(2);
                    userWalletTransaction.setBizType(2);
                    userWalletTransaction.setBizId(carOrder.getId());
                    userWalletTransaction.setTitle("支付订单");
                    userWalletTransaction.setDescription("您已支付修改订单: " + order.getLeaseOrderSn());
                    userWalletTransaction.setType(1);
                    userWalletTransaction.setAmount(order.getActualMoney());
                    userWalletTransactionMapper.insert(userWalletTransaction);
                    UserEntity user = userMapper.selectById(payDetails.getUserId());
                    Messages messageInfo = new Messages();
                    messageInfo.setUserId(user.getUserId());
                    messageInfo.setUserName(user.getUserName());
                    messageInfo.setTitle("订单修改通知");
                    messageInfo.setContent("您已成功修改订单");
                    messageInfo.setType(2);
                    messageInfo.setIsRead(0);
                    messageInfo.setCreateTime(LocalDateTime.now());
                    messageInfo.setDataId(carOrder.getId());
                    messagesMapper.insert(messageInfo);
                    CarShop carShop = carShopMapper.selectById(carOrder.getShopId());
                    if (carShop != null) {
                        UserEntity userEntity = userMapper.selectById(carShop.getUserId());
                        if (userEntity != null) {
                            Messages messageInfos = new Messages();
                            messageInfos.setUserId(userEntity.getUserId());
                            messageInfos.setUserName(userEntity.getUserName());
                            messageInfos.setTitle("订单通知");
                            messageInfos.setContent("您有客户修改订单成功，请查看");
                            messageInfos.setType(2);
                            messageInfos.setIsRead(0);
                            messageInfos.setCreateTime(LocalDateTime.now());
                            messageInfos.setDataId(carOrder.getId());
                            messagesMapper.insert(messageInfos);
                        }
                    }
                }
            }
        }
    }

    @Override
    public void payRenewOrder(String orderNo) {
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(orderNo);
        if (payDetails != null) {
            RenewInfo order = renewInfoMapper.selectOne(new LambdaQueryWrapper<RenewInfo>()
                    .eq(RenewInfo::getOrderNumber, orderNo));
            if (order != null) {
                CarOrder carOrder = carOrderMapper.selectById(order.getOrderId());
                order.setIsPay(1);
                order.setPayType(Integer.valueOf(payDetails.getPlatform()));
                order.setPayTime(payDetails.getPayTime());
                int result = renewInfoMapper.updateById(order);
                if (result > 0) {
                    UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                    userWalletTransaction.setUserId(payDetails.getUserId());
                    userWalletTransaction.setTransactionType(2);
                    userWalletTransaction.setDirection(2);
                    userWalletTransaction.setStatus(2);
                    userWalletTransaction.setBizType(2);
                    userWalletTransaction.setBizId(carOrder.getId());
                    userWalletTransaction.setTitle("支付订单");
                    userWalletTransaction.setDescription("您已支付续租订单: " + order.getOrderNumber());
                    userWalletTransaction.setType(1);
                    userWalletTransaction.setAmount(order.getRenewPrice());
                    userWalletTransactionMapper.insert(userWalletTransaction);
                    UserEntity user = userMapper.selectById(payDetails.getUserId());
                    Messages messageInfo = new Messages();
                    messageInfo.setUserId(user.getUserId());
                    messageInfo.setUserName(user.getUserName());
                    messageInfo.setTitle("续租订单通知");
                    messageInfo.setContent("您已成功续租订单");
                    messageInfo.setType(2);
                    messageInfo.setIsRead(0);
                    messageInfo.setCreateTime(LocalDateTime.now());
                    messageInfo.setDataId(carOrder.getId());
                    messagesMapper.insert(messageInfo);
                    CarShop carShop = carShopMapper.selectById(carOrder.getShopId());
                    if (carShop != null) {
                        UserEntity userEntity = userMapper.selectById(carShop.getUserId());
                        if (userEntity != null) {
                            Messages messageInfos = new Messages();
                            messageInfos.setUserId(userEntity.getUserId());
                            messageInfos.setUserName(userEntity.getUserName());
                            messageInfos.setTitle("订单续租通知");
                            messageInfos.setContent("您有客户续租订单，请查看");
                            messageInfos.setType(2);
                            messageInfos.setIsRead(0);
                            messageInfos.setCreateTime(LocalDateTime.now());
                            messageInfos.setDataId(carOrder.getId());
                            messagesMapper.insert(messageInfos);
                        }
                    }
                }
            }
        }
    }
}




