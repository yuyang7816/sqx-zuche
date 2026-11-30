package com.sqx.app.base.pay.controller;

import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.base.pay.service.WxService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;

/**
 * @author fang
 * @date 2020/2/26
 */
@RestController
@Tag(name = "用户端-微信支付")
@RequestMapping("/app/wxPay")
@Slf4j
public class ApiWeiXinPayController {

    @Autowired
    private WxService wxService;


    @Login
    @Operation(summary = "充值金额")
    @RequestMapping(value = "/payMoney", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payAppMoney(@Parameter(description = "用户id") @RequestAttribute("userId") Long userId,
                              @RequestParam(required = false) @Parameter(description = "金额") BigDecimal money,
                              @RequestParam(required = false) @Parameter(description = "1微信 1app微信 2微信公众号 3微信小程序") Integer classify) throws Exception {
        return wxService.payMoney(userId, money, null, classify);
    }


    @Login
    @Operation(summary = "支付正常订单")
    @RequestMapping(value = "/payOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payOrder(@RequestAttribute("userId") Long userId,
                           @RequestParam(required = false) @Parameter(description = "订单id") Long orderId,
                           @RequestParam(required = false) @Parameter(description = "1微信 1app微信 2微信公众号 3微信小程序") Integer classify) throws Exception {
        return wxService.payOrder(userId, orderId, classify);
    }

    @Login
    @Operation(summary = "支付修改租期订单")
    @RequestMapping(value = "/payModifyOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payModifyOrder(@RequestAttribute("userId") Long userId,
                                 @RequestParam(required = false) @Parameter(description = "订单id") Long orderId,
                                 @RequestParam(required = false) @Parameter(description = "1微信 1app微信 2微信公众号 3微信小程序") Integer classify) throws Exception {
        return wxService.payModifyOrder(userId, orderId, classify);
    }

    @Login
    @Operation(summary = "支付续租订单")
    @RequestMapping(value = "/payRenewOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payRenewOrder(@RequestAttribute("userId") Long userId,
                                @RequestParam(required = false) @Parameter(description = "订单id") Long orderId,
                                @RequestParam(required = false) @Parameter(description = "1微信 1app微信 2微信公众号 3微信小程序") Integer classify) throws Exception {
        return wxService.payRenewOrder(userId, orderId, classify);
    }

    @Login
    @Operation(summary = "开通会员")
    @RequestMapping(value = "/payVipOrder", method = RequestMethod.POST)
    @Transactional(rollbackFor = Exception.class)
    public Result payVipOrder(@RequestAttribute("userId") Long userId,
                              @RequestParam(required = false) @Parameter(description = "vipId") Long vipId,
                              @RequestParam(required = false) @Parameter(description = "1微信 1app微信 2微信公众号 3微信小程序") Integer classify) throws Exception {
        return wxService.payVipOrder(userId, vipId, classify);
    }

    @PostMapping("/notify")
    @Operation(summary = "app微信回调")
    public String wxPayNotify(HttpServletRequest request) {
        String resXml = "";
        try {
            InputStream inputStream = request.getInputStream();
            //将InputStream转换成xmlString
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            String line = null;
            try {
                while ((line = reader.readLine()) != null) {
                    sb.append(line + "\n");
                }
            } catch (IOException e) {
                log.info(e.getMessage());
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            resXml = sb.toString();
            String result = wxService.payBack(resXml, 1);
            log.info("成功");
            log.info(result);

            return result;
        } catch (Exception e) {
            log.info("微信手机支付失败:" + e.getMessage());
            String result = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
            log.info("失败");
            log.info(result);
            return result;
        }
    }

    @PostMapping("/notifyJsApi")
    @Operation(summary = "微信公众号回调")
    public String notifyJsApi(HttpServletRequest request) {
        String resXml = "";
        try {
            InputStream inputStream = request.getInputStream();
            //将InputStream转换成xmlString
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            String line = null;
            try {
                while ((line = reader.readLine()) != null) {
                    sb.append(line + "\n");
                }
            } catch (IOException e) {
                log.info(e.getMessage());
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            resXml = sb.toString();
            String result = wxService.payBack(resXml, 3);
            log.info("成功");
            log.info(result);
            return result;
        } catch (Exception e) {
            log.info("微信手机支付失败:" + e.getMessage());
            String result = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
            log.info("失败");
            log.info(result);
            return result;
        }
    }

    @PostMapping("/notifyMp")
    @Operation(summary = "微信小程序回调")
    public String notifyMp(HttpServletRequest request) {
        String resXml = "";
        try {
            InputStream inputStream = request.getInputStream();
            //将InputStream转换成xmlString
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            String line = null;
            try {
                while ((line = reader.readLine()) != null) {
                    sb.append(line + "\n");
                }
            } catch (IOException e) {
                log.info(e.getMessage());
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            resXml = sb.toString();
            String result = wxService.payBack(resXml, 2);
            log.info("成功");
            log.info(result);
            return result;
        } catch (Exception e) {
            log.info("微信手机支付失败:" + e.getMessage());
            String result = "<xml>" + "<return_code><![CDATA[FAIL]]></return_code>" + "<return_msg><![CDATA[报文为空]]></return_msg>" + "</xml> ";
            log.info("失败");
            log.info(result);
            return result;
        }
    }

}
