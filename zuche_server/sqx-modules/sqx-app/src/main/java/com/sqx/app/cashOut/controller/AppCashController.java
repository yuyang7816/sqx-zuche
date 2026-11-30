package com.sqx.app.cashOut.controller;

import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.cashOut.service.CashOutService;
import com.sqx.app.payDetails.service.PayDetailsService;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.common.core.domain.Result;
import com.sqx.common.mybatis.utils.PageUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * @author fang
 * @date 2020/5/15
 */
@Slf4j
@RestController
@Tag(name = "用户端-提现")
@RequestMapping(value = "/app/cash")
public class AppCashController {

    /**
     * 提现记录
     */
    @Autowired
    private CashOutService cashOutService;
    @Autowired
    private PayDetailsService payDetailsService;
    @Autowired
    private UserWalletTransactionMapper userWalletTransactionMapper;


    @Login
    @PostMapping(value = "/cashMoney")
    @Operation(summary = "发起提现")
    public Result cashMoney(@RequestAttribute("userId") Long userId,
                            @RequestParam(required = false) @Parameter(description = "金额") BigDecimal money,
                            @RequestParam(required = false) @Parameter(description = "1支付宝 2微信小程序  3微信公众号") Integer classify,
                            @RequestParam(required = false) @Parameter(description = "1用户提现 2商户提现")Integer type) {
        return cashOutService.cashMoney(userId, money, classify,type);
    }

  /*  @Login
    @RequestMapping(value = "/selectUserRechargeByUserId", method = RequestMethod.GET)
    @Operation(summary = "查询某个用户充值信息列表")
    @ResponseBody
    public Result selectUserRechargeByUserId(@RequestParam(required = false) @Parameter(description = "页码")int page,
                                             @RequestParam(required = false) @Parameter(description = "条数")int limit,
                                             @RequestParam(required = false) @Parameter(description = "开始时间")String startTime,
                                             @RequestParam(required = false) @Parameter(description = "结束时间")String endTime,
                                             @RequestAttribute("userId") Long userId,
                                             @RequestParam(required = false) @Parameter(description = "0待支付 1支付成功 2失败") Integer state) {
        return Result.success(payDetailsService.selectPayDetails(page, limit, startTime, endTime, userId, state,null,null,null,null));
    }*/

    @Login
    @RequestMapping(value = "/selectPayDetails", method = RequestMethod.GET)
    @Operation(summary = "查询提现记录列表")
    @ResponseBody
    public Result selectHelpProfit(@RequestParam(required = false) @Parameter(description = "页码")int page,
                                   @RequestParam(required = false) @Parameter(description = "条数")int limit,
                                   @RequestAttribute("userId") Long userId) {
        Map<String, Object> map = new HashMap<>();
        map.put("page", page);
        map.put("limit", limit);
        map.put("userId", userId);
        PageUtils pageUtils = cashOutService.selectCashOutList(map);
        return Result.success(pageUtils);
    }

//    @Login
//    @ApiOperation("钱包明细")
//    @GetMapping("/queryUserMoneyDetails")
//    public Result queryUserMoneyDetails(@RequestParam(required = false) @Parameter(description = "页码")Integer page,
//                                        @RequestParam(required = false) @Parameter(description = "条数")Integer limit,
//                                        @RequestAttribute("userId") Long userId,
//                                        @RequestParam(required = false) @Parameter(description = "用途 0充值余额 1支付订单 3下级分成 4退款 5信用分 6金币") Integer classify,
//                                        @RequestParam(required = false) @Parameter(description = "类型 1增加 2减少") Integer type) {
//        return userMoneyDetailsService.queryUserDetails(page, limit, userId, classify, type);
//    }

//    @Login
//    @PostMapping("refundPayDetails")
//    @Operation(summary = "退款")
//    public Result refundPayDetails( @RequestParam(required = false) @Parameter(description = "用户id")@RequestAttribute("userId") Long userId,
//                                    @RequestParam(required = false) @Parameter(description = "退款id")Long payId){
//        return payDetailsService.refundPayDetailsByUserId(userId,payId);
//    }

}