package com.sqx.app.base.pay.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.github.wxpay.sdk.WXPay;
import com.github.wxpay.sdk.WXPayConstants;
import com.github.wxpay.sdk.WXPayUtil;
import com.sqx.app.base.pay.config.WXConfig;
import com.sqx.app.base.pay.service.WxService;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.utils.AmountCalUtils;
import com.sqx.app.base.utils.MD5Util;
import com.sqx.app.base.utils.WXConfigUtil;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.mapper.CarInformationMapper;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.ModifyLease;
import com.sqx.app.order.domain.entity.RenewInfo;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.order.mapper.ModifyLeaseMapper;
import com.sqx.app.order.mapper.RenewInfoMapper;
import com.sqx.app.order.service.ICarOrderService;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.vip.plan.db.mapper.VipPlanMapper;
import com.sqx.app.vip.plan.domain.entity.VipPlan;
import com.sqx.app.vip.plan.service.VipPlanService;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import com.sqx.system.service.SysConfigService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/4/1 10:33
 */
@Service
@Slf4j
public class WxServiceImpl implements WxService {

    private static final String SPBILL_CREATE_IP = "127.0.0.1";
    private static final String TRADE_TYPE_APP = "APP";
    private static final String TRADE_TYPE_NATIVE = "NATIVE";
    private static final String TRADE_TYPE_JSAPI = "JSAPI";
    private static final String TRADE_TYPE_MWEB = "MWEB";

    @Resource
    private UserMapper userMapper;

    @Resource
    private CarOrderMapper carOrderMapper;

    @Resource
    private ModifyLeaseMapper modifyLeaseMapper;

    @Resource
    private RenewInfoMapper renewInfoMapper;

    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private VipPlanMapper vipPlanMapper;

    @Resource
    private ICarOrderService carOrderService;

    @Resource
    private VipPlanService vipPlanService;

    @Resource
    private UserWalletMapper userWalletMapper;

    @Resource
    private UserWalletTransactionMapper userWalletTransactionMapper;

    @Resource
    private CarInformationMapper carInformationMapper;

    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * 微信支付订单生成
     *
     * @param moneys     支付金额 带小数点
     * @param type       类型 1app  2 二维码支付  3小程序 公众号支付
     * @param userId     用户id
     * @param outTradeNo 单号
     * @return
     * @throws Exception
     */
    private Result pay(Double moneys, Integer type, Long userId, String outTradeNo) throws Exception {
        //h5服务域名配置
        SysConfigEntity oneu = sysConfigDao.queryByKey("sys_h5_domain");
        String url;
        if (type == 3) {
            url = oneu.getParamValue() + "/sqx_fast/app/wxPay/notifyJsApi";
        } else if (type == 2) {
            url = oneu.getParamValue() + "/sqx_fast/app/wxPay/notifyMp";
        } else {
            url = oneu.getParamValue() + "/sqx_fast/app/wxPay/notify";
        }
        String currentTimeMillis = (System.currentTimeMillis() / 1000) + "";
        //后台服务名称
        SysConfigEntity one = sysConfigDao.queryByKey("sys_server_name");
        log.info("回调地址：" + url);
        Double mul = AmountCalUtils.mul(moneys, 100);
        String money = String.valueOf(mul.intValue());
        String generateNonceStr = WXPayUtil.generateNonceStr();
        WXConfig config = new WXConfig();
        //微信小程序APPID        微信公众号APPID
        if (type == 1) {
            config.setAppId(sysConfigDao.queryByKey("sys_wechat_app_appid").getParamValue());
        } else if (type == 2) {
            config.setAppId(sysConfigDao.queryByKey("sys_wechat_h5_appid").getParamValue());
        } else {
            config.setAppId(sysConfigDao.queryByKey("sys_wechat_jsapi_appid").getParamValue());
        }
        //微信商户key
        config.setKey(sysConfigDao.queryByKey("pay_wechat_mch_key").getParamValue());
        //微信商户号mchId
        config.setMchId(sysConfigDao.queryByKey("pay_wechat_mch_id").getParamValue());
        WXPay wxpay = new WXPay(config);
        Map<String, String> data = new HashMap<>();
        data.put("appid", config.getAppID());
        data.put("mch_id", config.getMchID());
        data.put("nonce_str", generateNonceStr);
        String body = one.getParamValue();
        data.put("body", body);
        //生成商户订单号，不可重复
        data.put("out_trade_no", outTradeNo);
        data.put("total_fee", money);
        //自己的服务器IP地址
        data.put("spbill_create_ip", SPBILL_CREATE_IP);
        //异步通知地址（请注意必须是外网）
        data.put("notify_url", url);
        //交易类型
        data.put("trade_type", type == 1 ? TRADE_TYPE_APP : TRADE_TYPE_JSAPI);
        //附加数据，在查询API和支付通知中原样返回，该字段主要用于商户携带订单的自定义数据
        data.put("attach", "");
        data.put("sign", WXPayUtil.generateSignature(data, config.getKey(),
                WXPayConstants.SignType.MD5));
        if (type == 3 || type == 2) {
            UserEntity userEntity;
            userEntity = userMapper.selectById(userId);
            if (type == 3) {
                if (StringUtils.isNotBlank(userEntity.getMaOpenId())) {
                    data.put("openid", userEntity.getMaOpenId());
                }
            } else {
                data.put("openid", userEntity.getMpOpenId());
            }
        }
        //使用官方API请求预付订单
        Map<String, String> response = wxpay.unifiedOrder(data);
        for (String key : response.keySet()) {
            log.info("微信支付订单微信返回参数：keys:" + key + "    value:" + response.get(key).toString());
        }
        if ("SUCCESS".equals(response.get("return_code"))) {//主要返回以下5个参数
            if (type == 1) {
                Map<String, String> param = new HashMap<>();
                param.put("appid", config.getAppID());
                param.put("partnerid", response.get("mch_id"));
                param.put("prepayid", response.get("prepay_id"));
                param.put("package", "Sign=WXPay");
                param.put("noncestr", generateNonceStr);
                param.put("timestamp", currentTimeMillis);
                param.put("sign", WXPayUtil.generateSignature(param, config.getKey(),
                        WXPayConstants.SignType.MD5));
                param.put("outtradeno", outTradeNo);
                return Result.success(param);
            } else {
                Map<String, String> param = new HashMap<>();
                param.put("appid", config.getAppID());
                param.put("partnerid", response.get("mch_id"));
                param.put("prepayid", response.get("prepay_id"));
                param.put("noncestr", generateNonceStr);
                param.put("timestamp", currentTimeMillis);
                    /*param.put("sign", WXPayUtil.generateSignature(param, config.getKey(),
                            WXPayConstants.SignType.MD5));*/
                String stringSignTemp = "appId=" + config.getAppID() + "&nonceStr=" + generateNonceStr + "&package=prepay_id=" + response.get("prepay_id") + "&signType=MD5&timeStamp=" + currentTimeMillis + "" + "&key=" + config.getKey();
                String sign = MD5Util.md5Encrypt32Upper(stringSignTemp).toUpperCase();
                param.put("sign", sign);
                param.put("outtradeno", outTradeNo);
                param.put("package", "prepay_id=" + response.get("prepay_id"));//给前端返回的值
                param.put("mweb_url", response.get("mweb_url"));
                param.put("trade_type", response.get("trade_type"));
                param.put("return_msg", response.get("return_msg"));
                param.put("result_code", response.get("result_code"));
                param.put("signType", "MD5");
                return Result.success(param);
            }
        }
        return Result.failed("获取订单失败");
    }

    @Override
    public Result payMoney(Long userId, BigDecimal money, Long parentId, Integer classify) throws Exception {
        String generalOrder = GenUtil.genOrderNo();
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(LocalDateTime.now());
        payDetails.setOrderNo(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setAmount(money);
        payDetails.setPlatform(String.valueOf(classify));
        payDetails.setBusinessType(5);
        payDetailsMapper.insert(payDetails);
        return pay(money.doubleValue(), classify, userId, generalOrder);
    }

    @Override
    public Result payOrder(Long userId, Long orderId, Integer classify) throws Exception {
        CarOrder cardOrder = carOrderMapper.selectById(orderId);
        if (cardOrder == null) {
            return Result.failed("订单不存在");
        }
        if (cardOrder.getOrderStatus() != 1) {
            return Result.failed("订单已支付，请勿重复支付");
        }
        if (!cardOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        CarInformation carInformation = carInformationMapper.selectById(cardOrder.getCarInfoId());
        if (carInformation != null && carInformation.getStatus() != 1) {
            return Result.failed("该车辆已被租赁，请选择其他车辆");
        }
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(cardOrder.getOrderNo());
        if (payDetails != null) {
            payDetails.setUserId(userId);
            payDetails.setState(0);
            payDetails.setPlatform(String.valueOf(classify));
            payDetails.setAmount(cardOrder.getActualPrice());
            payDetails.setBusinessType(1);
            payDetailsMapper.updateById(payDetails);
        } else {
            payDetails = new PayDetails();
            payDetails.setOrderNo(cardOrder.getOrderNo());
            payDetails.setUserId(userId);
            payDetails.setState(0);
            payDetails.setPlatform(String.valueOf(classify));
            payDetails.setAmount(cardOrder.getActualPrice());
            payDetails.setBusinessType(1);
            payDetails.setCreateTime(LocalDateTime.now());
            payDetailsMapper.insert(payDetails);
        }
        return pay(payDetails.getAmount().doubleValue(), classify, userId, payDetails.getOrderNo());
    }

    @Override
    public Result payModifyOrder(Long userId, Long orderId, Integer classify) throws Exception {
        CarOrder cardOrder = carOrderMapper.selectById(orderId);
        if (cardOrder == null) {
            return Result.failed("订单不存在");
        }
        if (!cardOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        List<ModifyLease> modifyLeaseList = modifyLeaseMapper.selectList(new LambdaQueryWrapper<ModifyLease>()
                .eq(ModifyLease::getOrderId, orderId)
                .orderByDesc(ModifyLease::getCreateTime));
        if (modifyLeaseList == null || modifyLeaseList.isEmpty()) {
            return Result.failed("未找到修改的订单信息");
        }
        ModifyLease modifyLease = modifyLeaseList.get(0);
        if (modifyLease.getLeaseIsPay() == 1 && modifyLease.getActualMoney().compareTo(BigDecimal.ZERO) == 0) {
            return Result.failed("您已支付，请勿重复支付");
        }
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(modifyLease.getLeaseOrderSn());
        if (payDetails != null) {
            payDetails.setUserId(userId);
            payDetails.setState(0);
            payDetails.setPlatform(String.valueOf(classify));
            payDetails.setAmount(modifyLease.getActualMoney());
            payDetails.setBusinessType(2);
            payDetailsMapper.updateById(payDetails);
        } else {
            payDetails = new PayDetails();
            payDetails.setOrderNo(modifyLease.getLeaseOrderSn());
            payDetails.setUserId(userId);
            payDetails.setState(0);
            payDetails.setPlatform(String.valueOf(classify));
            payDetails.setAmount(modifyLease.getActualMoney());
            payDetails.setBusinessType(2);
            payDetails.setCreateTime(LocalDateTime.now());
            payDetailsMapper.insert(payDetails);
        }
        return pay(payDetails.getAmount().doubleValue(), classify, userId, payDetails.getOrderNo());
    }

    @Override
    public Result payRenewOrder(Long userId, Long orderId, Integer classify) throws Exception {
        CarOrder cardOrder = carOrderMapper.selectById(orderId);
        if (cardOrder == null) {
            return Result.failed("订单不存在");
        }
        if (!cardOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        List<RenewInfo> renewInfoList = renewInfoMapper.selectList(new LambdaQueryWrapper<RenewInfo>()
                .eq(RenewInfo::getOrderId, orderId));
        if (renewInfoList == null || renewInfoList.isEmpty()) {
            return Result.failed("此订单不存在续租信息！");
        }
        RenewInfo renewInfo = renewInfoList.get(0);
        if (renewInfo.getIsPay() == 1) {
            return Result.failed("此订单已支付续租！");
        }
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(renewInfo.getOrderNumber());
        if (payDetails != null) {
            payDetails.setUserId(userId);
            payDetails.setState(0);
            payDetails.setPlatform(String.valueOf(classify));
            payDetails.setAmount(renewInfo.getRenewPrice());
            payDetails.setBusinessType(3);
            payDetailsMapper.updateById(payDetails);
        } else {
            payDetails = new PayDetails();
            payDetails.setOrderNo(renewInfo.getOrderNumber());
            payDetails.setUserId(userId);
            payDetails.setState(0);
            payDetails.setPlatform(String.valueOf(classify));
            payDetails.setAmount(renewInfo.getRenewPrice());
            payDetails.setBusinessType(3);
            payDetails.setCreateTime(LocalDateTime.now());
            payDetailsMapper.insert(payDetails);
        }
        return pay(payDetails.getAmount().doubleValue(), classify, userId, payDetails.getOrderNo());
    }

    @Override
    public Result payVipOrder(Long userId, Long vipId, Integer classify) throws Exception {
        VipPlan vipPlan = vipPlanMapper.selectById(vipId);
        if (vipPlan == null) {
            return Result.failed("会员套餐不存在");
        }
        UserEntity user = userMapper.selectById(userId);
        if (user == null) {
            return Result.failed("用户不存在，请重新登录！");
        }
        if (user.getUserType() == 2){
            return Result.failed("商户不能购买会员");
        }
        PayDetails payDetails = new PayDetails();
        payDetails.setOrderNo(GenUtil.genOrderNo());
        payDetails.setUserId(userId);
        payDetails.setState(0);
        payDetails.setPlatform(String.valueOf(classify));
        payDetails.setAmount(vipPlan.getAmount());
        payDetails.setBusinessType(4);
        payDetails.setCreateTime(LocalDateTime.now());
        payDetails.setRelationId(vipPlan.getId());
        payDetailsMapper.insert(payDetails);
        return pay(payDetails.getAmount().doubleValue(), classify, userId, payDetails.getOrderNo());
    }

    /**
     * @param resXml
     * @param type   1微信 1app微信 2微信公众号 3微信小程序
     * @return
     */
    @Override
    public String payBack(String resXml, Integer type) {
        WXConfig config = null;
        try {
            config = new WXConfig();
        } catch (Exception e) {
            e.printStackTrace();
        }
        log.error("进入回调了！！！");
        if (type == 1) {
            config.setAppId(sysConfigDao.queryByKey("pay_wx_app_id").getParamValue());
        } else if (type == 2) {
            config.setAppId(sysConfigDao.queryByKey("pay_wx_h5_app_id").getParamValue());
        } else {
            config.setAppId(sysConfigDao.queryByKey("pay_wx_jsapi_app_id").getParamValue());
        }
        config.setKey(sysConfigDao.queryByKey("pay_wx_mch_key").getParamValue());
        config.setMchId(sysConfigDao.queryByKey("pay_wx_mch_id").getParamValue());
        WXPay wxpay = new WXPay(config);
        String xmlBack = "";
        Map<String, String> notifyMap = null;
        try {
            notifyMap = WXPayUtil.xmlToMap(resXml);         // 调用官方SDK转换成map类型数据
            if (wxpay.isPayResultNotifySignatureValid(notifyMap)) {//验证签名是否有效，有效则进一步处理
                log.error("验证成功！！！");
                String return_code = notifyMap.get("return_code");//状态
                String out_trade_no = notifyMap.get("out_trade_no");//商户订单号
                if (return_code.equals("SUCCESS")) {
                    log.error("验证成功222！！！");
                    if (out_trade_no != null) {
                        log.error("订单号！！！" + out_trade_no);
                        reentrantReadWriteLock.writeLock().lock();
                        try {
                            PayDetails payDetails = payDetailsMapper.selectOne(new LambdaQueryWrapper<PayDetails>()
                                    .eq(PayDetails::getOrderNo, out_trade_no));
                            payDetailsMapper.updateState(payDetails.getId(), 1, sdf.format(new Date()), "");
                            if (payDetails.getState() == 0) {
                                //支付正常订单
                                if (payDetails.getBusinessType() == 1) {
                                    carOrderService.payOrder(payDetails.getOrderNo());
                                    // 支付修改后的订单
                                } else if (payDetails.getBusinessType() == 2) {
                                    carOrderService.payModifyOrder(payDetails.getOrderNo());
                                    // 支付续租订单
                                } else if (payDetails.getBusinessType() == 3) {
                                    carOrderService.payRenewOrder(payDetails.getOrderNo());
                                    // 支付会员订单
                                } else if (payDetails.getBusinessType() == 4) {
                                    vipPlanService.payVipOrder(payDetails.getOrderNo());
                                    // 支付充值订单
                                } else if (payDetails.getBusinessType() == 5) {
                                    UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                                            .eq(UserWallet::getUserId, payDetails.getUserId()));
                                    if (userWallet == null) {
                                        userWallet = new UserWallet();
                                        userWallet.setUserId(payDetails.getUserId());
                                        userWallet.setAmount(payDetails.getAmount());
                                        userWallet.setShopAmount(BigDecimal.ZERO);
                                        userWallet.setCreateTime(LocalDateTime.now());
                                        userWalletMapper.insert(userWallet);
                                    } else {
                                        userWalletMapper.incr(payDetails.getUserId(), payDetails.getAmount());
                                    }
                                    UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
                                    userWalletTransaction.setUserId(payDetails.getUserId());
                                    userWalletTransaction.setTransactionType(1);
                                    userWalletTransaction.setAmount(payDetails.getAmount());
                                    userWalletTransaction.setStatus(2);
                                    userWalletTransaction.setDirection(1);
                                    userWalletTransaction.setTitle("余额充值");
                                    userWalletTransaction.setDescription("余额充值：" + payDetails.getAmount());
                                    userWalletTransaction.setBizId(payDetails.getId());
                                    userWalletTransaction.setBizType(7);
                                    userWalletTransaction.setCreateTime(LocalDateTime.now());
                                    userWalletTransaction.setType(1);
                                    userWalletTransactionMapper.insert(userWalletTransaction);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            log.error("微信支付回调异常：" + e.getMessage(), e);
                        } finally {
                            reentrantReadWriteLock.writeLock().unlock();
                        }
                        log.error("微信手机支付回调成功订单号:" + out_trade_no + "");
                        xmlBack = "<xml>" + "<return_code><![CDATA[SUCCESS]]></return_code>" + "<return_msg><![CDATA[OK]]></return_msg>" + "</xml> ";
                    } else {
                        log.error("微信手机支付回调成功订单号:" + out_trade_no + "");
                        xmlBack = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
                    }
                } else {
                }
                return xmlBack;
            } else {
                // 签名错误，如果数据里没有sign字段，也认为是签名错误
                log.error("手机支付回调通知签名错误");
                xmlBack = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
                return xmlBack;
            }
        } catch (Exception e) {
            log.error("手机支付回调通知失败" + e.getMessage(), e);
            xmlBack = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
        }
        return xmlBack;
    }

    @Override
    public boolean refund(String ordersNo, BigDecimal refundMoney) {
        WXConfigUtil config = null;
        String h5Url = sysConfigDao.queryByKey("sys_h5_domain").getParamValue().split("://")[1];
        String filePath = "/www/wwwroot/" + h5Url + "/service/apiclient_cert.p12";
        try {
            config = new WXConfigUtil(filePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
        String commInfoId;
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(ordersNo);
        if (refundMoney == null) {
            refundMoney = payDetails.getAmount();
        }
        Integer payWay = Integer.valueOf(payDetails.getPlatform());
        //orders.getPayWay(); //1app微信 2微信公众号 3微信小程序
        switch (payWay) {
            case 1:
                commInfoId = "sys_wechat_app_appid";
                break; //appId
            case 2:
                commInfoId = "sys_wechat_h5_appid";
                break; //公众号id
            case 3:
                commInfoId = "sys_wechat_jsapi_appid";
                break; //小程序id
            default:
                return false;
        }
        config.setAppId(sysConfigDao.queryByKey(commInfoId).getParamValue());
        config.setKey(sysConfigDao.queryByKey("pay_wechat_mch_key").getParamValue());
        config.setMchId(sysConfigDao.queryByKey("pay_wechat_mch_id").getParamValue());
        WXPay wxpay = new WXPay(config);
        Map<String, String> data = new HashMap<>();
        data.put("appid", config.getAppID());
        data.put("mch_id", config.getMchID());
        data.put("nonce_str", WXPayUtil.generateNonceStr());
        try {
            data.put("sign", WXPayUtil.generateSignature(data, config.getKey(), WXPayConstants.SignType.MD5));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        data.put("out_trade_no", payDetails.getOrderNo()); //订单号,支付单号一致
        data.put("out_refund_no", GenUtil.genOrderNo()); //退款单号，同一笔用不同的退款单号
        BigDecimal multiply = refundMoney.multiply(BigDecimal.valueOf(100));
        String fee = String.valueOf(multiply.intValue());
        String total = String.valueOf(payDetails.getAmount().multiply(BigDecimal.valueOf(100)).intValue());
        data.put("total_fee", total); //1块等于微信支付传入100);
        data.put("refund_fee", fee); //1块等于微信支付传入100);
        //使用官方API退款
        try {
            Map<String, String> response = wxpay.refund(data);
            if ("SUCCESS".equals(response.get("return_code"))) {//主要返回以下5个参数
                System.err.println("退款成功");
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            log.info("微信退款异常：" + e.getMessage(), e);
            e.printStackTrace();
            return false;
        }
    }
}
