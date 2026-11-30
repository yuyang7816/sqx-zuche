package com.sqx.app.base.pay.controller;

import com.alipay.api.AlipayApiException;
import com.alipay.api.internal.util.AlipaySignature;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.base.pay.config.AliPayConstants;
import com.sqx.app.base.pay.service.AliPayService;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.order.service.ICarOrderService;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.vip.plan.service.VipPlanService;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.utils.DateUtils;
import com.sqx.system.db.mapper.SysConfigDao;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 支付宝支付处理--暂不做同步处理、回调方式使用异步
 */
@Slf4j
@RestController
@Tag(name = "支付宝支付")
@RequestMapping("/app/aliPay")
public class AliPayController {
    @Autowired
    private AliPayService aliPayService;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Resource
    private ICarOrderService carOrderService;

    @Resource
    private VipPlanService vipPlanService;

    @Resource
    private UserMapper userMapper;

    @Resource
    private UserWalletMapper userWalletMapper;

    @Resource
    private UserWalletTransactionMapper userWalletTransactionMapper;


    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Login
    @Operation(summary = "充值金额")
    @RequestMapping(value = "/payMoney", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payAppMoney(@RequestAttribute("userId") Long userId,
                              @RequestParam(required = false) @Parameter(description = "金额") BigDecimal money,
                              @RequestParam(required = false) @Parameter(description = "支付方式 4支付宝APP支付 5支付宝H5支付") Integer classify) {
        return aliPayService.payMoney(userId, money, null, classify);
    }


    @Login
    @Operation(summary = "支付正常订单")
    @RequestMapping(value = "/payOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payOrder(@RequestAttribute("userId") Long userId,
                           @RequestParam(required = false) @Parameter(description = "订单id") Long orderId,
                           @RequestParam(required = false) @Parameter(description = "支付宝 4app支付 5H5支付") Integer classify) throws Exception {
        return aliPayService.payOrder(userId, orderId, classify);
    }

    @Login
    @Operation(summary = "支付修改租期订单")
    @RequestMapping(value = "/payModifyOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payModifyOrder(@RequestAttribute("userId") Long userId,
                                 @RequestParam(required = false) @Parameter(description = "订单id") Long orderId,
                                 @RequestParam(required = false) @Parameter(description = "支付宝 4app支付 5H5支付") Integer classify) throws Exception {
        return aliPayService.payModifyOrder(userId, orderId, classify);
    }

    @Login
    @Operation(summary = "支付续租订单")
    @RequestMapping(value = "/payRenewOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payRenewOrder(@RequestAttribute("userId") Long userId,
                                @RequestParam(required = false) @Parameter(description = "订单id") Long orderId,
                                @RequestParam(required = false) @Parameter(description = "支付宝 4app支付 5H5支付") Integer classify) throws Exception {
        return aliPayService.payRenewOrder(userId, orderId, classify);
    }

    @Login
    @Operation(summary = "开通会员")
    @RequestMapping(value = "/payVipOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payVipOrder(@RequestAttribute("userId") Long userId,
                              @RequestParam(required = false) @Parameter(description = "vipId") Long vipId,
                              @RequestParam(required = false) @Parameter(description = "支付宝 4app支付 5H5支付") Integer classify) throws Exception {
        return aliPayService.payVipOrder(userId, vipId, classify);
    }


    @RequestMapping(value = "/notifyApp", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public void notifyApp(HttpServletRequest request, HttpServletResponse response) {
        //获取支付宝POST过来反馈信息
        Map<String, String> params = new HashMap<String, String>();
        Map requestParams = request.getParameterMap();
        for (Iterator iter = requestParams.keySet().iterator(); iter.hasNext(); ) {
            String name = (String) iter.next();
            String[] values = (String[]) requestParams.get(name);
            String valueStr = "";
            for (int i = 0; i < values.length; i++) {
                valueStr = (i == values.length - 1) ? valueStr + values[i]
                        : valueStr + values[i] + ",";
            }
            //乱码解决，这段代码在出现乱码时使用。
            //valueStr = new String(valueStr.getBytes("ISO-8859-1"), "utf-8");
            params.put(name, valueStr);
        }
        try {
            log.info("回调成功！！！");
            boolean flag = false;
            String pay = sysConfigDao.queryByKey("pay_ali_mode").getParamValue();
            if ("1".equals(pay)) {
                flag = AlipaySignature.rsaCheckV1(params, sysConfigDao.queryByKey("pay_ali_public_key").getParamValue(),
                        AliPayConstants.CHARSET, "RSA2");
            } else {
                String urls = sysConfigDao.queryByKey("pay_ali_alipay_public_cert_path").getParamValue();
                flag = AlipaySignature.rsaCertCheckV1(params, urls + "/alipayCertPublicKey_RSA2.crt",
                        AliPayConstants.CHARSET, "RSA2");
            }
            log.info(flag + "回调验证信息");
            if (flag) {
                String tradeStatus = params.get("trade_status");
                if ("TRADE_SUCCESS".equals(tradeStatus) || "TRADE_FINISHED".equals(tradeStatus)) {
                    //支付宝返回的订单编号
                    String outTradeNo = params.get("out_trade_no");
                    log.error(outTradeNo);
                    //支付宝支付单号
                    String tradeNo = params.get("trade_no");
                    PayDetails payDetails = payDetailsMapper.selectOne(new LambdaQueryWrapper<PayDetails>()
                            .eq(PayDetails::getOrderNo, outTradeNo));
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
                    writeResponse(response, "success");
                }
            }
        } catch (AlipayApiException e) {
            e.printStackTrace();
            log.info("回调验证失败！！！");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeResponse(HttpServletResponse response, String content) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(content);
        response.getWriter().flush();
        response.getWriter().close();
    }
}
