package com.sqx.app.cashOut.controller;


import com.alibaba.fastjson.JSON;
import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.CertAlipayRequest;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayFundTransToaccountTransferRequest;
import com.alipay.api.request.AlipayFundTransUniTransferRequest;
import com.alipay.api.response.AlipayFundTransToaccountTransferResponse;
import com.alipay.api.response.AlipayFundTransUniTransferResponse;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.pay.config.AliPayConstants;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.base.utils.AmountCalUtils;
import com.sqx.app.base.utils.EasyPoi.ExcelUtils;
import com.sqx.app.cashOut.domain.entity.AliPayWithdrawModel;
import com.sqx.app.cashOut.domain.entity.CashOut;
import com.sqx.app.cashOut.service.CashOutService;
import com.sqx.app.payDetails.service.PayDetailsService;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.mybatis.utils.PageUtils;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.service.transferbatch.TransferBatchService;
import com.wechat.pay.java.service.transferbatch.model.InitiateBatchTransferRequest;
import com.wechat.pay.java.service.transferbatch.model.InitiateBatchTransferResponse;
import com.wechat.pay.java.service.transferbatch.model.TransferDetailInput;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * @author fang
 * @date 2020/5/15
 */
@Slf4j
@RestController
@Tag(name = "管理端-提现相关")
@RequestMapping(value = "/cash")
public class CashController {

    /**
     * 充值记录
     */
    @Autowired
    private PayDetailsService payDetailsService;

    /**
     * 提现记录
     */
    @Autowired
    private CashOutService cashOutService;
    /**
     * app用户
     */
    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private MessagesMapper messagesMapper;

    @Autowired
    private SysConfigDao sysConfigDao;

    @Autowired
    private UserWalletMapper userWalletMapper;

    @Autowired
    private UserWalletTransactionMapper userWalletTransactionMapper;

    public static TransferBatchService service;
    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);

    @RequestMapping(value = "/sendMsgByUserId", method = RequestMethod.GET)
    @Operation(summary = "管理平台主动推送消息(指定用户)")
    @ResponseBody
    public Result sendMsgByUserId(@RequestParam(required = false) @Parameter(description = "标题") String title,
                                  @RequestParam(required = false) @Parameter(description = "内容") String content,
                                  @RequestParam(required = false) @Parameter(description = "用户id") Long userId) {
        UserEntity user = userMapper.selectById(userId);
        send(user, title, content);
        return Result.success();
    }


    @RequestMapping(value = "/sendMsg", method = RequestMethod.GET)
    @Operation(summary = "管理平台主动推送消息")
    @ResponseBody
    public Result sendMsg(@RequestParam(required = false) @Parameter(description = "标题") String title,
                          @RequestParam(required = false) @Parameter(description = "内容") String content,
                          @RequestParam(required = false) @Parameter(description = "电话") String phone,
                          @RequestParam(required = false) @Parameter(description = "1手机号推送 2所有人推送") Integer flag) {
        if (flag == 1) {
            //根据手机号推送
            UserEntity userByPhone = userMapper.selectOne(new LambdaQueryWrapper<UserEntity>()
                    .eq(UserEntity::getPhone, phone));
            if (null == userByPhone) {
                return Result.failed(-100, "手机号不存在！");
            }
            send(userByPhone, title, content);
        } else {
            //所有人推送
            List<UserEntity> userInfos = userMapper.selectList(new LambdaQueryWrapper<>());
            //用户数量较大  使用多线程推送  根据用户数量进行拆分  同时按照3个线程进行推送
            int count = userInfos.size() / 3;
            new Thread(() -> {
                for (int i = 0; i < count; i++) {
                    send(userInfos.get(i), title, content);
                }
            }).start();
            new Thread(() -> {
                for (int i = count; i < count * 2; i++) {
                    send(userInfos.get(i), title, content);
                }
            }).start();
            new Thread(() -> {
                for (int i = count * 2; i < userInfos.size(); i++) {
                    send(userInfos.get(i), title, content);
                }
            }).start();
           /* for(UserInfo userByPhone:userInfos){

            }*/
        }
        return Result.success();
    }

    private void send(UserEntity userByPhone, String title, String content) {
        if (userByPhone.getClientid() != null) {
            userService.pushToSingle(title, content, userByPhone.getClientid());
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        Messages messageInfo = new Messages();
        messageInfo.setContent(content);
        messageInfo.setTitle(title);
        messageInfo.setUserName(userByPhone.getUserName());
        messageInfo.setUserId(userByPhone.getUserId());
        messageInfo.setType(1);
        messageInfo.setIsRead(0);
        messageInfo.setCreateTime(LocalDateTime.now());
        messagesMapper.insert(messageInfo);
    }


    @RequestMapping(value = "/selectCashOut", method = RequestMethod.GET)
    @Operation(summary = "获取最新的提现信息")
    @ResponseBody
    public Result selectCashOut() {
        return Result.success(cashOutService.selectCashOutLimit3());
    }

//    @RequestMapping(value = "/selectSumPay", method = RequestMethod.GET)
//    @Operation(summary = "查询用户充值金额")
//    @ResponseBody
//    public Result selectSumPay(@RequestParam(required = false) @Parameter(description = "开始时间") String createTime,@RequestParam(required = false) @Parameter(description = "结束时间") String endTime,
//                               @RequestParam(required = false) @Parameter(description = "用户id") Long userId) {
//        return Result.success(payDetailsService.selectSumPay(createTime, endTime, userId));
//    }

//    @RequestMapping(value = "/selectUserRecharge", method = RequestMethod.GET)
//    @Operation(summary = "查询所有用户充值信息列表")
//    @ResponseBody
//    public Result selectUserRecharge(@RequestParam(required = false) @Parameter(description = "页码")int page,
//                                     @RequestParam(required = false) @Parameter(description = "条数")int limit,
//                                     @RequestParam(required = false) @Parameter(description = "开始时间")String startTime,
//                                     @RequestParam(required = false) @Parameter(description = "结束时间")String endTime,
//                                     @RequestParam(required = false) @Parameter(description = "0待支付 1支付成功 2失败")Integer state,
//                                     @RequestParam(required = false) @Parameter(description = "手机号")String phone,
//                                     @RequestParam(required = false) @Parameter(description = "用户名")String userName,
//                                     @RequestParam(required = false) @Parameter(description = "订单号")String orderId,
//                                     @RequestParam(required = false) @Parameter(description = "支付方式")Integer classify) {
//        return Result.success(payDetailsService.selectPayDetails(page, limit, startTime, endTime, null, state,phone,userName,orderId,classify));
//    }

//    @RequestMapping(value = "/selectUserRechargeByUserId", method = RequestMethod.GET)
//    @Operation(summary = "查询某个用户充值信息列表")
//    @ResponseBody
//    public Result selectUserRechargeByUserId(@RequestParam(required = false) @Parameter(description = "页码")int page,
//                                             @RequestParam(required = false) @Parameter(description = "条数")int limit,
//                                             @RequestParam(required = false) @Parameter(description = "开始时间")String startTime,
//                                             @RequestParam(required = false) @Parameter(description = "结束时间")String endTime,
//                                             @RequestParam(required = false) @Parameter(description = "用户id")Long userId,
//                                             @RequestParam(required = false) @Parameter(description = "0待支付 1支付成功 2失败")Integer state) {
//        return Result.success(payDetailsService.selectPayDetails(page, limit, startTime, endTime, userId, state,null,null,null,null));
//    }

//    @RequestMapping(value = "/selectUserRechargeByUserIdApp", method = RequestMethod.GET)
//    @Operation(summary = "查询某个用户充值信息列表")
//    @ResponseBody
//    public Result selectUserRechargeByUserIdApp(@RequestParam(required = false) @Parameter(description = "页码")int page,
//                                                @RequestParam(required = false) @Parameter(description = "条数")int limit,
//                                                @RequestParam(required = false) @Parameter(description = "开始时间")String startTime,
//                                                @RequestParam(required = false) @Parameter(description = "结束时间")String endTime,
//                                                @RequestParam(required = false) @Parameter(description = "用户id")Long userId) {
//        return Result.success(payDetailsService.selectPayDetails(page, limit, startTime, endTime, userId, 1,null,null,null,null));
//    }

    @RequestMapping(value = "/selectPayDetails", method = RequestMethod.GET)
    @Operation(summary = "查询提现记录列表")
    @ResponseBody
    public Result selectHelpProfit(@RequestParam(required = false) @Parameter(description = "页码") int page,
                                   @RequestParam(required = false) @Parameter(description = "条数") int limit,
                                   @RequestParam(required = false) @Parameter(description = "支付宝名称") String zhifubaoName,
                                   @RequestParam(required = false) @Parameter(description = "支付宝账号") String zhifubao,
                                   @RequestParam(required = false) @Parameter(description = "用户id") String userId,
                                   @RequestParam(required = false) @Parameter(description = "提现方式 1支付宝 2微信小程序  3微信公众号") Integer classify,
                                   @RequestParam(required = false) @Parameter(description = "状态 0待转账 1成功 -1退款") Integer state) {
        Map<String, Object> map = new HashMap<>();
        map.put("page", page);
        map.put("limit", limit);
        map.put("zhifubaoName", zhifubaoName);
        map.put("zhifubao", zhifubao);
        map.put("userId", userId);
        map.put("classify", classify);
        map.put("state", state);
        PageUtils pageUtils = cashOutService.selectCashOutList(map);
        return Result.success(pageUtils);
    }


    @Operation(summary = "财务提现统计")
    @GetMapping("/statisticsCashMoney")
    public Result statisticsMoney(@RequestParam(required = false) @Parameter(description = "时间（年月日）") String time,
                                  @RequestParam(required = false) @Parameter(description = "筛选1 按年月日 2年月 3年") Integer flag) {
        // 累计提现金额(所有的)
        Double sumMoney = cashOutService.sumMoney(time, flag);
        // 累计提现笔数(所有的)
        Integer countMoney = cashOutService.countMoney(time, flag);
        // 待转账次数
        Integer stayMoney = cashOutService.stayMoney(time, flag);
        // 待提现金额
        BigDecimal daiTXMoney = cashOutService.daiTXMoney(time, flag);
        // 累计已提现金额（成功的）
        BigDecimal yiTXMoney = cashOutService.yiTXMoney(time, flag);
        // 累计提现次数(成功的)
        Integer yiTXCount = cashOutService.yiTXCount(time, flag);
        // 微信总提现次数
        Integer weiXinXCXMoney = cashOutService.weiXinXCXMoney(time, flag);
        // 支付宝总提现次数
        Integer zfbMoneyCount = cashOutService.zfbMoneyCount(time, flag);
        // 微信已提现金额
        BigDecimal weiXinMoney = cashOutService.weiXinMoney(time, flag);
        // 支付宝已提现金额
        BigDecimal zfbMoney = cashOutService.zfbMoney(time, flag);
        // 申请提现金额
        BigDecimal applyMoney = cashOutService.daiTXMoney(time, flag);
        // 拒绝提现金额
        BigDecimal refuseMoney = cashOutService.refuseMoney(time, flag);
        // 拒绝提现笔数
        Integer refuseMoneyCount = cashOutService.refuseMoneyCount(time, flag);


        Map<String, Object> map = new HashMap<>();
        map.put("sumMoney", sumMoney == null ? 0.00 : sumMoney);
        map.put("countMoney", countMoney == null ? 0 : countMoney);
        map.put("stayMoney", stayMoney == null ? 0 : stayMoney);
        map.put("daiTXMoney", daiTXMoney == null ? 0.00 : daiTXMoney);
        map.put("yiTXMoney", yiTXMoney == null ? 0.00 : yiTXMoney);
        map.put("yiTXCount", yiTXCount == null ? 0 : yiTXCount);
        map.put("weiXinXCXMoney", weiXinXCXMoney == null ? 0 : weiXinXCXMoney);
        map.put("weiXinMoney", weiXinMoney == null ? 0.00 : weiXinMoney);
        map.put("zfbMoney", zfbMoney == null ? 0.00 : zfbMoney);
        map.put("applyMoney", applyMoney == null ? 0.00 : applyMoney);
        map.put("refuseMoney", refuseMoney == null ? 0.00 : refuseMoney);
        map.put("zfbMoneyCount", zfbMoneyCount == null ? 0 : zfbMoneyCount);
        map.put("refuseMoneyCount", refuseMoneyCount == null ? 0 : refuseMoneyCount);
        return Result.success(map);
    }


//    @Operation(summary = "充值统计")
//    @GetMapping("/payMember")
//    public Result payMember(@RequestParam(required = false) @Parameter(description = "时间（年月日）")String time,
//                            @RequestParam(required = false) @Parameter(description = "筛选1 按年月日 2年月 3年")Integer flag,
//                            @RequestParam(required = false) @Parameter(description = "支付方式 1支付宝 2微信公众号  3微信小程序")Integer payClassify) {
//        Double sumMoney = payDetailsService.selectSumPayByClassify(time, flag, null, payClassify);
//        Double weiXinGZHMoney = payDetailsService.selectSumPayByClassify(time, flag, 2, payClassify);
//        Double weiXinXCXMoney = payDetailsService.selectSumPayByClassify(time, flag, 3, payClassify);
//        Map<String, Object> map = new HashMap<>();
//        map.put("sumMoney", sumMoney == null ? 0.00 : sumMoney);
//        map.put("weiXinGZHMoney", weiXinGZHMoney == null ? 0.00 : weiXinGZHMoney);
//        map.put("weiXinXCXMoney", weiXinXCXMoney == null ? 0.00 : weiXinXCXMoney);
//        return Result.success(map);
//    }


    @RequestMapping(value = "/alipay", method = RequestMethod.POST)
    @Operation(summary = "管理平台确认提现")
    @ResponseBody
    public Result alipayPay(@RequestParam(required = false) @Parameter(description = "提现id") Long cashId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            CashOut one = cashOutService.selectById(cashId);
            if (one.getClassify() == null || one.getClassify() == 1) {
                return cashAliPay(one);
            } else {
                return cashWxPay(one);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("转账异常" + e.getMessage());
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.failed("系统繁忙，请稍后再试！");
    }


    public Result cashAliPay(CashOut one) {
        //提现订单
        log.error("进来了！！！");
        //订单记录不为空
        if (one == null) {
            return Result.failed("提现记录不存在！");
        }
        //订单状态不是待转帐
        if (one.getState() != 0) {
            return Result.failed(9999, one.getZhifubaoName() + "转账失败！原因是用户已转账");
        }
        //订单编号为空
        if (StringUtils.isEmpty(one.getOrderNumber())) {
            one.setOrderNumber(String.valueOf(System.currentTimeMillis()));
        }
        //配置文件对象
        SysConfigEntity commonInfo = sysConfigDao.queryByKey("alipay_transfer");

        SysConfigEntity name = sysConfigDao.queryByKey("sys_server_name");
        if (commonInfo.getParamValue() != null && commonInfo.getParamValue().equals("1")) {

            try {
                CertAlipayRequest certAlipayRequest = new CertAlipayRequest();
                certAlipayRequest.setServerUrl("https://openapi.alipay.com/gateway.do");  //gateway:支付宝网关（固定）https://openapi.alipay.com/gateway.do
                certAlipayRequest.setAppId(sysConfigDao.queryByKey("pay_ali_appid").getParamValue());  //APPID 即创建应用后生成,详情见创建应用并获取 APPID
                certAlipayRequest.setPrivateKey(sysConfigDao.queryByKey("pay_ali_private_key").getParamValue());  //开发者应用私钥，由开发者自己生成
                certAlipayRequest.setFormat("json");  //参数返回格式，只支持 json 格式
                certAlipayRequest.setCharset(AliPayConstants.CHARSET);  //请求和签名使用的字符编码格式，支持 GBK和 UTF-8
                certAlipayRequest.setSignType(AliPayConstants.SIGNTYPE);  //商户生成签名字符串所使用的签名算法类型，目前支持 RSA2 和 RSA，推荐商家使用 RSA2。
                SysConfigEntity url = sysConfigDao.queryByKey("pay_ali_alipay_public_cert_path");
                certAlipayRequest.setCertPath(url.getParamValue() + "/appCertPublicKey.crt"); //应用公钥证书路径（app_cert_path 文件绝对路径）
                certAlipayRequest.setAlipayPublicCertPath(url.getParamValue() + "/alipayCertPublicKey_RSA2.crt"); //支付宝公钥证书文件路径（alipay_cert_path 文件绝对路径）
                certAlipayRequest.setRootCertPath(url.getParamValue() + "/alipayRootCert.crt");  //支付宝CA根证书文件路径（alipay_root_cert_path 文件绝对路径）
                AlipayClient alipayClient = new DefaultAlipayClient(certAlipayRequest);
                AlipayFundTransUniTransferRequest request = new AlipayFundTransUniTransferRequest();
                // 转账场景：佣金报酬
                SysConfigEntity transfer_scene_name = sysConfigDao.queryByKey("alipay_payout");
                request.setBizContent("{" +
                        "\"out_biz_no\":\"" + one.getOrderNumber() + "\"," +             //订单编号
                        "\"trans_amount\":" + new BigDecimal(one.getMoney()) + "," +     //转账金额
                        "\"product_code\":\"TRANS_ACCOUNT_NO_PWD\"," +
                        "\"biz_scene\":\"DIRECT_TRANSFER\"," +
                        "\"order_title\":\"" + name.getParamValue() + "佣金结算" + "\"," +
                        "\"transfer_scene_name\":\"" + transfer_scene_name.getParamValue() + "\"," +
                        "\"transfer_scene_report_infos\":[" +
                        "{" +
                        "\"info_type\":\"" + transfer_scene_name.getParamValue() + "说明\"," +
                        "\"info_content\":\"" + name.getParamValue() + "佣金结算" + "\"" +
                        "}" +
                        "]," +
                        "\"payee_info\":{" +
                        "\"identity\":\"" + one.getZhifubao() + "\"," +                  //支付宝账号
                        "\"identity_type\":\"ALIPAY_LOGON_ID\"," +
                        "\"name\":\"" + one.getZhifubaoName() + "\"," +                  //支付宝名称
                        "}," +
                        "\"remark\":\"" + name.getParamValue() + "佣金结算" + "\"" +
                        "}");
                AlipayFundTransUniTransferResponse response = null;
                response = alipayClient.certificateExecute(request);
                log.error("支付宝转账返回值：" + response.getBody());
                //如果转账成功
                if (AliPayConstants.SUCCESS_CODE.equalsIgnoreCase(response.getCode())) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    //修改状态为转账成功
                    one.setState(1);
                    //设置转账时间
                    one.setOutAt(sdf.format(new Date()));
                    //更新转账订单
                    cashOutService.update(one);
                    //查询用户
                    UserEntity userInfo = userMapper.selectById(one.getUserId());
                    cashOutService.cashOutSuccess(userInfo, one.getOutAt(), one.getMoney(), one.getZhifubao(),
                            sysConfigDao.queryByKey("sys_h5_domain").getParamValue(), one.getId());

                    return Result.success(one.getZhifubaoName() + "转账成功");
                } else {
                    return Result.failed(9999, one.getZhifubaoName() + "转账失败！" + response.getSubMsg());
                }
            } catch (AlipayApiException e) {
                log.error("零钱提现异常原因:" + e.getMessage());
                e.printStackTrace();
                return Result.failed(9999, one.getZhifubaoName() + "转账失败！" + e.getMessage());
            }
        } else if (commonInfo.getParamValue() != null && commonInfo.getParamValue().equals("2")) {
            AlipayClient alipayClient = new DefaultAlipayClient(AliPayConstants.REQUEST_URL,
                    sysConfigDao.queryByKey("pay_ali_appid").getParamValue(),
                    sysConfigDao.queryByKey("pay_ali_private_key").getParamValue(), AliPayConstants.FORMAT,
                    AliPayConstants.CHARSET, sysConfigDao.queryByKey("pay_ali_public_key").getParamValue(), AliPayConstants.SIGNTYPE);
            val aliPayWithdrawModel = AliPayWithdrawModel.builder()
                    .out_biz_no(one.getOrderNumber())
                    .amount(new BigDecimal(one.getMoney()))
                    .payee_account(one.getZhifubao())
                    .payee_real_name(one.getZhifubaoName())
                    .payee_type(AliPayConstants.PAY_TYPE)
                    .remark(name.getParamValue())
                    .build();
            String json = JSON.toJSONString(aliPayWithdrawModel);
            //实例化连接对象
            AlipayFundTransToaccountTransferRequest withdrawRequest = new AlipayFundTransToaccountTransferRequest();
            withdrawRequest.setBizContent(json);
            try {
                AlipayFundTransToaccountTransferResponse response = alipayClient.execute(withdrawRequest);
                if (AliPayConstants.SUCCESS_CODE.equalsIgnoreCase(response.getCode())) {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    //修改状态为转账成功
                    one.setState(1);
                    //设置转账时间
                    one.setOutAt(sdf.format(new Date()));
                    //更新转账订单
                    cashOutService.update(one);
                    //查询用户
                    UserEntity userInfo = userMapper.selectById(one.getUserId());
                    cashOutService.cashOutSuccess(userInfo, one.getOutAt(), one.getMoney(), one.getZhifubao(),
                            sysConfigDao.queryByKey("sys_h5_domain").getParamValue(), one.getId());
                    return Result.success(one.getZhifubaoName() + "转账成功");
                } else {
                    return Result.failed(9999, one.getZhifubaoName() + "转账失败！" + response.getSubMsg());
                }
            } catch (AlipayApiException e) {
                log.error("零钱提现异常原因:" + e.getMessage());
                e.printStackTrace();
                return Result.failed(9999, one.getZhifubaoName() + "转账失败！" + e.getMessage());

            }
        } else {
            //人工转账后改变状态的
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date now = new Date();
            one.setState(1);
            one.setOutAt(sdf.format(now));
            cashOutService.update(one);
            UserEntity userInfo = userMapper.selectById(one.getUserId());
            cashOutService.cashOutSuccess(userInfo, one.getOutAt(), one.getMoney(), one.getZhifubao(),
                    sysConfigDao.queryByKey("sys_h5_domain").getParamValue(), one.getId());
            return Result.success(one.getZhifubaoName() + "转账成功");
        }
    }


    private Result cashWxPay(CashOut one) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        UserEntity userEntity = userMapper.selectById(one.getUserId());
        if (StringUtils.isEmpty(one.getOrderNumber())) {
            one.setOrderNumber(String.valueOf(System.currentTimeMillis()));
        }
        String value = sysConfigDao.queryByKey("wx_withdrawal_method").getParamValue();
        if ("1".equals(value)) {
            double v = Double.parseDouble(one.getMoney());
            Double mul = AmountCalUtils.mul(v, 100);
            Integer amount = mul.intValue();

            /** 商户号 */
            String merchantId = sysConfigDao.queryByKey("pay_wechat_mch_id").getParamValue();
            /** 商户API私钥路径 */
            String privateKeyPath = sysConfigDao.queryByKey("wechat_pay_cert_path").getParamValue();
            /** 商户证书序列号 */
            String merchantSerialNumber = sysConfigDao.queryByKey("merchant_serial_no").getParamValue();
            /** 商户APIV3密钥 */
            String apiV3Key = sysConfigDao.queryByKey("api_v3_key").getParamValue();
            Config config = new RSAAutoCertificateConfig.Builder()
                    .merchantId(merchantId)
                    .privateKeyFromPath(privateKeyPath)
                    .merchantSerialNumber(merchantSerialNumber)
                    .apiV3Key(apiV3Key)
                    .build();
            service = new TransferBatchService.Builder().config(config).build();
            InitiateBatchTransferRequest initiateBatchTransferRequest =
                    new InitiateBatchTransferRequest();
            if (one.getClassify() == 2) {
                SysConfigEntity mchAppId = sysConfigDao.queryByKey("sys_wechat_jsapi_appid");
                initiateBatchTransferRequest.setAppid(mchAppId.getParamValue());
            } else if (one.getClassify() == 3) {
                SysConfigEntity mchAppId = sysConfigDao.queryByKey("sys_wechat_h5_appid");
                initiateBatchTransferRequest.setAppid(mchAppId.getParamValue());
            }
            SysConfigEntity one1 = sysConfigDao.queryByKey("sys_server_name");
            //【商家批次单号】 商户系统内部的商家批次单号，要求此参数只能由数字、大小写字母组成，在商户系统内部唯一
            initiateBatchTransferRequest.setOutBatchNo(one.getOrderNumber());
            //【批次名称】 该笔批量转账的名称
            initiateBatchTransferRequest.setBatchName(one1.getParamValue() + "提现金额到账");
            //【批次备注】 转账说明，UTF8编码，最多允许32个字符
            initiateBatchTransferRequest.setBatchRemark(one1.getParamValue() + "提现金额到账");
            //【转账总金额】 转账金额单位为“分”。转账总金额必须与批次内所有明细转账金额之和保持一致，否则无法发起转账操作
            initiateBatchTransferRequest.setTotalAmount(amount.longValue());
            //【转账总笔数】 一个转账批次单最多发起一千笔转账。转账总笔数必须与批次内所有明细之和保持一致，否则无法发起转账操作
            initiateBatchTransferRequest.setTotalNum(1);
            {
                //【转账明细列表】 发起批量转账的明细列表，最多一千笔
                List<TransferDetailInput> transferDetailListList = new ArrayList<>();
                {
                    TransferDetailInput transferDetailInput = new TransferDetailInput();
                    //【商家明细单号】 商户系统内部区分转账批次单下不同转账明细单的唯一标识，要求此参数只能由数字、大小写字母组成
                    transferDetailInput.setOutDetailNo(one.getOrderNumber());
                    //【转账金额】 转账金额单位为“分”
                    transferDetailInput.setTransferAmount(amount.longValue());
                    //【转账备注】 单条转账备注（微信用户会收到该备注），UTF8编码，最多允许32个字符
                    transferDetailInput.setTransferRemark(one1.getParamValue() + "提现金额到账");
                    //【收款用户openid】 商户appid下，某用户的openid

                    if (one.getClassify() == 2) {
                        transferDetailInput.setOpenid(userEntity.getMaOpenId());
                    } else if (one.getClassify() == 3) {
                        transferDetailInput.setOpenid(userEntity.getMpOpenId());
                    }


                    //【收款用户姓名】 收款方真实姓名。支持标准RSA算法和国密算法，公钥由微信侧提供
                    //明细转账金额<0.3元时，不允许填写收款用户姓名
                    //明细转账金额 >= 2,000元时，该笔明细必须填写收款用户姓名
                    //同一批次转账明细中的姓名字段传入规则需保持一致，也即全部填写、或全部不填写
                    //若商户传入收款用户姓名，微信支付会校验用户openID与姓名是否一致，并提供电子回单
                    //transferDetailInput.setUserName("757b340b45ebef5467rter35gf464344v3542sdf4t6re4tb4f54ty45t4yyry45");
                    transferDetailListList.add(transferDetailInput);
                }
                initiateBatchTransferRequest.setTransferDetailList(
                        transferDetailListList);
            }
            //【转账场景ID】 该批次转账使用的转账场景，如不填写则使用商家的默认场景，如无默认场景可为空，可前往“商家转账到零钱-前往功能”中申请。
            //如：1001-现金营销
            //initiateBatchTransferRequest.setTransferSceneId("1000");
            //【通知地址】 异步接收微信支付结果通知的回调地址，通知url必须为公网可访问的url，必须为https，不能携带参数。
            //initiateBatchTransferRequest.setNotifyUrl("https://www.weixin.qq.com/wxpay/pay.php");
            try {
                InitiateBatchTransferResponse response = service.initiateBatchTransfer(initiateBatchTransferRequest);
                one.setState(1);
                one.setOutAt(sdf.format(new Date()));
                cashOutService.update(one);
                if (userEntity != null && userEntity.getMaOpenId() != null) {
                    //提现通知消息
                    cashOutService.cashOutSuccess(userEntity, one.getOutAt(), one.getMoney(), one.getZhifubao(),
                            sysConfigDao.queryByKey("sys_h5_domain").getParamValue(), one.getId());
                }
                Messages messageInfo = new Messages();
                messageInfo.setContent(one.getMoney() + "提现已到账");
                messageInfo.setTitle("提现到账");
                if (userEntity != null) {
                    messageInfo.setUserId(userEntity.getUserId());
                    messageInfo.setUserName(userEntity.getUserName());
                }
                messageInfo.setType(2);
                messageInfo.setIsRead(0);
                messageInfo.setCreateTime(LocalDateTime.now());
                messageInfo.setDataId(one.getId());
                messagesMapper.insert(messageInfo);
                return Result.success(userEntity.getUserName() + "转账成功");
            } catch (Exception e) {
                e.printStackTrace();
                String message = e.getMessage();
                int i = message.indexOf("\"message\":\"");
                int i1 = message.indexOf("\"}]");
                String substring = message.substring(i + 11, i1);
                return Result.failed("转账失败！原因：" + substring);
            }
        } else {
            Date now = new Date();
            one.setState(1);
            one.setOutAt(sdf.format(now));
            cashOutService.update(one);
            UserEntity userInfo = userMapper.selectById(one.getUserId());
            cashOutService.cashOutSuccess(userInfo, one.getOutAt(), one.getMoney(), one.getZhifubao(),
                    sysConfigDao.queryByKey("sys_h5_domain").getParamValue(), one.getId());
            return Result.success(userEntity.getUserName() + "转账成功");
        }

    }


    @RequestMapping(value = "/refund", method = RequestMethod.POST)
    @Operation(summary = "管理平台退款")
    @ResponseBody
    public Result refund(@RequestParam(required = false) @Parameter(description = "提现id") Long cashId,
                         @RequestParam(required = false) @Parameter(description = "原因内容") String content) {
        CashOut one = cashOutService.selectById(cashId);
        if (one == null) {
            return Result.failed("提现信息不存在");
        }
        //将状态为待提现的退款
        if (one.getState() != 0) {
            return Result.failed(-100, "状态错误，已经转账或退款!");
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date now = new Date();
        //修改提现订单状态
        one.setState(-1);
        one.setRefund(content);
        one.setOutAt(sdf.format(now));
        cashOutService.update(one);
        Long userId = one.getUserId();
        UserEntity userInfo = userMapper.selectById(userId);
        if (userInfo != null) {
            //将金额退还
            BigDecimal cashMoney = BigDecimal.valueOf(one.getRate()).add(new BigDecimal(one.getMoney()));
            UserWalletTransaction userMoneyDetails = new UserWalletTransaction();
            userMoneyDetails.setUserId(userInfo.getUserId());
            userMoneyDetails.setTitle("[退款提醒]退款：" + cashMoney);
            userMoneyDetails.setDescription("退款原因：" + content);
            userMoneyDetails.setType(one.getType());
            userMoneyDetails.setDirection(1);
            userMoneyDetails.setBizType(11);
            userMoneyDetails.setBizId(one.getId());
            userMoneyDetails.setTransactionType(9);
            userMoneyDetails.setAmount(cashMoney);
            userMoneyDetails.setStatus(2);
            userMoneyDetails.setCreateTime(LocalDateTime.now());
            userWalletTransactionMapper.insert(userMoneyDetails);
            UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                    .eq(UserWallet::getUserId, userInfo.getUserId()));
            if (one.getType() == 1) {
                userWallet.setAmount(userWallet.getAmount().add(cashMoney));
            } else {
                userWallet.setShopAmount(userWallet.getShopAmount().add(cashMoney));
            }
            userWalletMapper.updateById(userWallet);
//            cashOutService.updateMayMoney(1, userId, cashMoney.doubleValue());
            cashOutService.refundSuccess(userInfo, one.getOutAt(), one.getMoney(),
                    sysConfigDao.queryByKey("sys_h5_domain").getParamValue(), content, one.getId());
        }
        return Result.success();
    }

    @PostMapping(value = "/cashMoney")
    @Operation(summary = "发起提现")
    public Result cashMoney(@RequestParam(required = false) @Parameter(description = "用户id") Long userId,
                            @RequestParam(required = false) @Parameter(description = "金额") BigDecimal money,
                            @RequestParam(required = false) @Parameter(description = "提现方式 1支付宝 2微信小程序  3微信公众号") Integer classify,
                            @RequestParam(required = false) @Parameter(description = "1用户提现 2商户提现") Integer type) {
        return cashOutService.cashMoney(userId, money, classify, type);
    }

    @GetMapping("/exportExcel")
    public void cashListExcel(@RequestParam(required = false) @Parameter(description = "提现实体") CashOut cashOut,
                              @RequestParam(required = false) @Parameter(description = "开始时间") String startTime,
                              @RequestParam(required = false) @Parameter(description = "结束时间") String endTime, HttpServletResponse response) throws IOException {
        List<CashOut> list = cashOutService.selectAdminHelpProfit(null, null, startTime, endTime, cashOut).getRecords();
        ExcelUtils.exportExcel(list, "提现统计表", "提现统计Sheet", CashOut.class, "提现统计表", response);
    }

    @RequestMapping(value = "/selectAdminHelpProfit", method = RequestMethod.GET)
    @Operation(summary = "管理员查询提现记录列表")
    @ResponseBody
    public Result selectAdminHelpProfit(@RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                        @RequestParam(required = false) @Parameter(description = "条数") Integer limit,
                                        @RequestParam(required = false) @Parameter(description = "开始时间") String startTime,
                                        @RequestParam(required = false) @Parameter(description = "结束时间") String endTime,
                                        CashOut cashOut) {
        return Result.success(cashOutService.selectAdminHelpProfit(page, limit, startTime, endTime, cashOut));
    }

}