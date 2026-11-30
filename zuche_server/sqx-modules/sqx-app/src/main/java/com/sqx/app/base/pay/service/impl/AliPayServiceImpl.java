package com.sqx.app.base.pay.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.CertAlipayRequest;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradeAppPayModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.domain.CardOrderInfo;
import com.alipay.api.request.AlipayTradeAppPayRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.request.AlipayTradeWapPayRequest;
import com.alipay.api.response.AlipayTradeAppPayResponse;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.wxpay.sdk.WXPay;
import com.github.wxpay.sdk.WXPayConstants;
import com.github.wxpay.sdk.WXPayUtil;
import com.sqx.app.base.pay.config.AliPayConstants;
import com.sqx.app.base.pay.config.WXConfig;
import com.sqx.app.base.pay.service.AliPayService;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.utils.AmountCalUtils;
import com.sqx.app.base.utils.MD5Util;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.mapper.CarInformationMapper;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.ModifyLease;
import com.sqx.app.order.domain.entity.RenewInfo;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.order.mapper.ModifyLeaseMapper;
import com.sqx.app.order.mapper.RenewInfoMapper;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.vip.plan.db.mapper.VipPlanMapper;
import com.sqx.app.vip.plan.domain.entity.VipPlan;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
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
 * @create： 2026/4/1 13:15
 */
@Service
@Slf4j
public class AliPayServiceImpl implements AliPayService {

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
    private CarInformationMapper carInformationMapper;

    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    public Result payMoney(Long userId, BigDecimal money, Long parentId, Integer classify) {
        SysConfigEntity one = sysConfigDao.queryByKey("sys_h5_domain");
        SysConfigEntity one3 = sysConfigDao.queryByKey("sys_server_name");
        String name = one3 == null ? "余额充值" : one3.getParamValue();
        String generalOrder = GenUtil.genOrderNo();
        String url = one.getParamValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getParamValue() + "/sqx_fast/my/wallet/recharge";
        PayDetails payDetails = new PayDetails();
        payDetails.setState(0);
        payDetails.setCreateTime(LocalDateTime.now());
        payDetails.setOrderNo(generalOrder);
        payDetails.setUserId(userId);
        payDetails.setAmount(money);
        payDetails.setPlatform(String.valueOf(classify));
        payDetails.setBusinessType(5);
        payDetailsMapper.insert(payDetails);
        if (classify == 4) {
            return payApp(generalOrder, name, money, url);
        }
        return payH5(generalOrder, name, money, url, returnUrl);
    }


    @Override
    public Result payOrder(Long userId, Long orderId, Integer classify){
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
        if (carInformation != null && carInformation.getStatus() != 1){
            return Result.failed("该车辆已被租赁，请选择其他车辆");
        }
        SysConfigEntity one = sysConfigDao.queryByKey("sys_h5_domain");
        SysConfigEntity one3 = sysConfigDao.queryByKey("sys_server_name");
        String name = one3 == null ? "支付订单" : one3.getParamValue();
        String url = one.getParamValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getParamValue() + "/sqx_fast/subpackage/order/index";
        PayDetails payDetails = payDetailsMapper.selectByOrderNo(cardOrder.getOrderNo());
        if (payDetails != null) {
            payDetails.setUserId(userId);
            payDetails.setState(0);
            payDetails.setPlatform(String.valueOf(classify));
            payDetails.setAmount(cardOrder.getActualPrice());
            payDetails.setBusinessType(1);
            payDetails.setRelationId(cardOrder.getId());
            payDetails.setExtend(String.valueOf(cardOrder.getShopId()));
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
            payDetails.setRelationId(cardOrder.getId());
            payDetails.setExtend(String.valueOf(cardOrder.getShopId()));
            payDetailsMapper.insert(payDetails);
        }
        if (classify == 4) {
            return payApp(payDetails.getOrderNo(),name, payDetails.getAmount(), url);
        } else {
            return payH5(payDetails.getOrderNo(), name, payDetails.getAmount(), url, returnUrl);
        }
    }

    @Override
    public Result payModifyOrder(Long userId, Long orderId, Integer classify){
        CarOrder cardOrder = carOrderMapper.selectById(orderId);
        if (cardOrder == null) {
            return Result.failed("订单不存在");
        }
        if (!cardOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        SysConfigEntity one = sysConfigDao.queryByKey("sys_h5_domain");
        SysConfigEntity one3 = sysConfigDao.queryByKey("sys_server_name");
        String name = one3 == null ? "支付修改后的订单" : one3.getParamValue();
        String url = one.getParamValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getParamValue() + "/sqx_fast/subpackage/order/index";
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
            payDetails.setRelationId(cardOrder.getId());
            payDetails.setExtend(String.valueOf(cardOrder.getShopId()));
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
            payDetails.setRelationId(cardOrder.getId());
            payDetails.setExtend(String.valueOf(cardOrder.getShopId()));
            payDetailsMapper.insert(payDetails);
        }
        if (classify == 4) {
            return payApp(payDetails.getOrderNo(),name, payDetails.getAmount(), url);
        } else {
            return payH5(payDetails.getOrderNo(), name, payDetails.getAmount(), url, returnUrl);
        }
    }

    @Override
    public Result payRenewOrder(Long userId, Long orderId, Integer classify){
        CarOrder cardOrder = carOrderMapper.selectById(orderId);
        if (cardOrder == null) {
            return Result.failed("订单不存在");
        }
        if (!cardOrder.getUserId().equals(userId)) {
            return Result.failed("您无权操作此订单！");
        }
        SysConfigEntity one = sysConfigDao.queryByKey("sys_h5_domain");
        SysConfigEntity one3 = sysConfigDao.queryByKey("sys_server_name");
        String name = one3 == null ? "支付续租订单" : one3.getParamValue();
        String url = one.getParamValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getParamValue() + "/sqx_fast/subpackage/order/index";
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
            payDetails.setRelationId(cardOrder.getId());
            payDetails.setExtend(String.valueOf(cardOrder.getShopId()));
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
            payDetails.setRelationId(cardOrder.getId());
            payDetails.setExtend(String.valueOf(cardOrder.getShopId()));
            payDetailsMapper.insert(payDetails);
        }
        if (classify == 4) {
            return payApp(payDetails.getOrderNo(),name, payDetails.getAmount(), url);
        } else {
            return payH5(payDetails.getOrderNo(), name, payDetails.getAmount(), url, returnUrl);
        }
    }

    @Override
    public Result payVipOrder(Long userId, Long vipId, Integer classify) {
        VipPlan vipPlan = vipPlanMapper.selectById(vipId);
        if (vipPlan == null){
            return Result.failed("会员套餐不存在");
        }
        UserEntity user = userMapper.selectById(userId);
        if (user == null) {
            return Result.failed("用户不存在，请重新登录！");
        }
        if (user.getUserType() == 2){
            return Result.failed("商户不能购买会员");
        }
        SysConfigEntity one = sysConfigDao.queryByKey("sys_h5_domain");
        SysConfigEntity one3 = sysConfigDao.queryByKey("sys_server_name");
        String name = one3 == null ? "支付续租订单" : one3.getParamValue();
        String url = one.getParamValue() + "/sqx_fast/app/aliPay/notifyApp";
        String returnUrl = one.getParamValue() + "/sqx_fast/pages/my/index";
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
        if (classify == 4) {
            return payApp(payDetails.getOrderNo(),name, payDetails.getAmount(), url);
        } else {
            return payH5(payDetails.getOrderNo(), name, payDetails.getAmount(), url, returnUrl);
        }
    }

    public Result payApp(String generalOrder, String name, BigDecimal money, String url) {
        try {
            String pay = sysConfigDao.queryByKey("pay_ali_mode").getParamValue();
            if ("1".equals(pay)) {
                //实例化客户端
                AlipayClient alipayClient = new DefaultAlipayClient("https://openapi.alipay.com/gateway.do",
                        sysConfigDao.queryByKey("pay_ali_appid").getParamValue(),
                        sysConfigDao.queryByKey("pay_ali_private_key").getParamValue(), "json", AliPayConstants.CHARSET,
                        sysConfigDao.queryByKey("pay_ali_public_key").getParamValue(), "RSA2");
                //实例化具体API对应的request类,类名称和接口名称对应,当前调用接口名称：alipay.trade.app.pay
                AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
                //SDK已经封装掉了公共参数，这里只需要传入业务参数。以下方法为sdk的model入参方式(model和biz_content同时存在的情况下取biz_content)。
                AlipayTradeAppPayModel model = new AlipayTradeAppPayModel();
                model.setBody(name);
                model.setSubject(name);
                model.setOutTradeNo(generalOrder);
                model.setTimeoutExpress("30m");
                model.setTotalAmount(String.valueOf(money));
                model.setProductCode("QUICK_MSECURITY_PAY");
                request.setBizModel(model);
                request.setNotifyUrl(url);
                AlipayTradeAppPayResponse response = alipayClient.sdkExecute(request);
                if (response.isSuccess()) {
                    return Result.success(response.getBody());
                } else {
                    return Result.failed("获取订单失败！");
                }
            } else {
                //构造client
                CertAlipayRequest certAlipayRequest = new CertAlipayRequest();
                //设置网关地址
                certAlipayRequest.setServerUrl("https://openapi.alipay.com/gateway.do");
                //设置应用Id
                certAlipayRequest.setAppId(sysConfigDao.queryByKey("pay_ali_appid").getParamValue());
                //设置应用私钥
                certAlipayRequest.setPrivateKey(sysConfigDao.queryByKey("pay_ali_private_key").getParamValue());
                //设置请求格式，固定值json
                certAlipayRequest.setFormat("json");
                //设置字符集
                certAlipayRequest.setCharset(AliPayConstants.CHARSET);
                //设置签名类型
                certAlipayRequest.setSignType(AliPayConstants.SIGNTYPE);
                SysConfigEntity urls = sysConfigDao.queryByKey("pay_ali_alipay_public_cert_path");
                certAlipayRequest.setCertPath(urls.getParamValue() + "/appCertPublicKey.crt"); //应用公钥证书路径（app_cert_path 文件绝对路径）
                certAlipayRequest.setAlipayPublicCertPath(urls.getParamValue() + "/alipayCertPublicKey_RSA2.crt"); //支付宝公钥证书文件路径（alipay_cert_path 文件绝对路径）
                certAlipayRequest.setRootCertPath(urls.getParamValue() + "/alipayRootCert.crt");  //支付宝CA根证书文件路径（alipay_root_cert_path 文件绝对路径）
                //构造client
                AlipayClient alipayClient = new DefaultAlipayClient(certAlipayRequest);

                //实例化具体API对应的request类,类名称和接口名称对应,当前调用接口名称：alipay.trade.app.pay
                AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
                //SDK已经封装掉了公共参数，这里只需要传入业务参数。以下方法为sdk的model入参方式(model和biz_content同时存在的情况下取biz_content)。
                AlipayTradeAppPayModel model = new AlipayTradeAppPayModel();
                model.setBody(name);
                model.setSubject(name);
                model.setOutTradeNo(generalOrder);
                model.setTimeoutExpress("30m");
                model.setTotalAmount(money + "");
                model.setProductCode("QUICK_MSECURITY_PAY");
                request.setBizModel(model);
                request.setNotifyUrl(url);
                //这里和普通的接口调用不同，使用的是sdkExecute
                AlipayTradeAppPayResponse response = alipayClient.sdkExecute(request);
                if (response.isSuccess()) {
                    return Result.success(response.getBody());
                }
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
        }
        return Result.failed(-100, "获取订单失败！");
    }

    public Result payH5(String generalOrder, String name, BigDecimal money, String url, String returnUrl) {
        String pay = sysConfigDao.queryByKey("pay_ali_mode").getParamValue();
        try {
            if ("1".equals(pay)) {
                AlipayClient alipayClient = new DefaultAlipayClient("https://openapi.alipay.com/gateway.do",
                        sysConfigDao.queryByKey("pay_ali_appid").getParamValue(),
                        sysConfigDao.queryByKey("pay_ali_private_key").getParamValue(), "json", AliPayConstants.CHARSET,
                        sysConfigDao.queryByKey("pay_ali_public_key").getParamValue(), "RSA2");
                AlipayTradeWapPayRequest alipayRequest = new AlipayTradeWapPayRequest();
                JSONObject order = new JSONObject();
                order.put("out_trade_no", generalOrder); //订单号
                order.put("subject", name); //商品标题
                order.put("product_code", "QUICK_WAP_WAY");
                order.put("body", name);//商品名称
                order.put("total_amount", money); //金额
                alipayRequest.setBizContent(order.toString());
                //在公共参数中设置回跳和通知地址
                alipayRequest.setNotifyUrl(url);
                //通知页面地址
                alipayRequest.setReturnUrl(returnUrl);
                String form = alipayClient.pageExecute(alipayRequest).getBody();
                return Result.success(form);
            } else {
                //构造client
                CertAlipayRequest certAlipayRequest = new CertAlipayRequest();
                //设置网关地址
                certAlipayRequest.setServerUrl("https://openapi.alipay.com/gateway.do");
                //设置应用Id
                certAlipayRequest.setAppId(sysConfigDao.queryByKey("pay_ali_appid").getParamValue());
                //设置应用私钥
                certAlipayRequest.setPrivateKey(sysConfigDao.queryByKey("pay_ali_private_key").getParamValue());
                //设置请求格式，固定值json
                certAlipayRequest.setFormat("json");
                //设置字符集
                certAlipayRequest.setCharset(AliPayConstants.CHARSET);
                //设置签名类型
                certAlipayRequest.setSignType(AliPayConstants.SIGNTYPE);
                SysConfigEntity urls = sysConfigDao.queryByKey("pay_ali_alipay_public_cert_path");
                certAlipayRequest.setCertPath(urls.getParamValue() + "/appCertPublicKey.crt"); //应用公钥证书路径（app_cert_path 文件绝对路径）
                certAlipayRequest.setAlipayPublicCertPath(urls.getParamValue() + "/alipayCertPublicKey_RSA2.crt"); //支付宝公钥证书文件路径（alipay_cert_path 文件绝对路径）
                certAlipayRequest.setRootCertPath(urls.getParamValue() + "/alipayRootCert.crt");  //支付宝CA根证书文件路径（alipay_root_cert_path 文件绝对路径）
                //构造client
                AlipayClient alipayClient = new DefaultAlipayClient(certAlipayRequest);
                AlipayTradeWapPayRequest alipayRequest = new AlipayTradeWapPayRequest();
                com.alibaba.fastjson.JSONObject order = new JSONObject();
                order.put("out_trade_no", generalOrder); //订单号
                order.put("subject", name); //商品标题
                order.put("product_code", "QUICK_WAP_WAY");
                order.put("body", name);//商品名称
                order.put("total_amount", money + ""); //金额
                alipayRequest.setBizContent(order.toString());
                alipayRequest.setNotifyUrl(url); //在公共参数中设置回跳和通知地址
                alipayRequest.setReturnUrl(returnUrl); //线上通知页面地址
                String form = alipayClient.pageExecute(alipayRequest).getBody();
                return Result.success(form);
            }

        } catch (AlipayApiException e) {
            log.error("CreatPayOrderForH5", e);
        }
        return Result.failed("获取订单信息错误！");
    }

    @Override
    public boolean aliRefund(String orderId, BigDecimal refundMoney) {
        PayDetails payDetails = new PayDetails();
        try {
            payDetails = payDetailsMapper.selectOne(new LambdaQueryWrapper<PayDetails>()
                    .eq(PayDetails::getOrderNo, orderId));
            if (refundMoney == null) {
                refundMoney = payDetails.getAmount();
            }
            String pay = sysConfigDao.queryByKey("pay_ali_mode").getParamValue();
            if ("1".equals(pay)) {
                AlipayClient alipayClient = new DefaultAlipayClient("https://openapi.alipay.com/gateway.do",
                        sysConfigDao.queryByKey("pay_ali_appid").getParamValue(),
                        sysConfigDao.queryByKey("pay_ali_private_key").getParamValue(),
                        "json", AliPayConstants.CHARSET, sysConfigDao.queryByKey("pay_ali_public_key").getParamValue(), "RSA2");
                AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
                AlipayTradeRefundModel model = new AlipayTradeRefundModel();
                model.setOutTradeNo(payDetails.getOrderNo()); //订单号
                model.setRefundAmount(refundMoney + ""); //退款金额
                model.setOutRequestNo(payDetails.getOrderNo()); //退款单号
                request.setBizModel(model);
                AlipayTradeRefundResponse response = alipayClient.execute(request);
                if (response.isSuccess()) {
                    return true;
                } else {
                    return false;
                }
            } else {
                //构造client
                CertAlipayRequest certAlipayRequest = new CertAlipayRequest();
                //设置网关地址
                certAlipayRequest.setServerUrl("https://openapi.alipay.com/gateway.do");
                //设置应用Id
                certAlipayRequest.setAppId(sysConfigDao.queryByKey("pay_ali_appid").getParamValue());
                //设置应用私钥
                certAlipayRequest.setPrivateKey(sysConfigDao.queryByKey("pay_ali_private_key").getParamValue());
                //设置请求格式，固定值json
                certAlipayRequest.setFormat("json");
                //设置字符集
                certAlipayRequest.setCharset(AliPayConstants.CHARSET);
                //设置签名类型
                certAlipayRequest.setSignType(AliPayConstants.SIGNTYPE);
                SysConfigEntity urls = sysConfigDao.queryByKey("pay_ali_alipay_public_cert_path");
                certAlipayRequest.setCertPath(urls.getParamValue() + "/appCertPublicKey.crt"); //应用公钥证书路径（app_cert_path 文件绝对路径）
                certAlipayRequest.setAlipayPublicCertPath(urls.getParamValue() + "/alipayCertPublicKey_RSA2.crt"); //支付宝公钥证书文件路径（alipay_cert_path 文件绝对路径）
                certAlipayRequest.setRootCertPath(urls.getParamValue() + "/alipayRootCert.crt");  //支付宝CA根证书文件路径（alipay_root_cert_path 文件绝对路径）
                //构造client
                AlipayClient alipayClient = new DefaultAlipayClient(certAlipayRequest);
                AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
                AlipayTradeRefundModel model = new AlipayTradeRefundModel();
                model.setOutTradeNo(payDetails.getOrderNo()); //订单号
                model.setRefundAmount(refundMoney + ""); //退款金额
                model.setOutRequestNo(payDetails.getOrderNo()); //退款单号
                request.setBizModel(model);
                AlipayTradeRefundResponse response = alipayClient.certificateExecute(request);
                if (response.isSuccess()) {
                    return true;
                } else {
                    return false;
                }
            }

        } catch (AlipayApiException e) {
            e.printStackTrace();
            log.error("支付宝退款失败！，订单号" + payDetails.getOrderNo() + "，失败原因：" + e.getMessage(), e);
        }
        return false;
    }

}
