package com.sqx.app.sysEvaluate.controller;

import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.sysEvaluate.service.SysEvaluateService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/3/27 17:21
 */
@RestController
@Slf4j
@Tag(name = "用户端-评价管理")
@RequestMapping("/app/evaluate")
public class AppEvaluateController {

    @Resource
    private SysEvaluateService sysEvaluateService;

    /**
     * 用户评价
     *
     * @param userId           用户id
     * @param shopId           店铺id
     * @param evaluateMessage  评价内容
     * @param satisfactionFlag 评级 1:非常差 2:差 3:一般 4:满意 5:非常满意
     * @param evaluateImg      评价图片
     * @param orderId          订单id
     * @return
     */
    @Login
    @PostMapping("/appEvaluate")
    @Operation(summary = "用户评价")
    public Result appEvaluate(@RequestAttribute Long userId,
                              @Parameter(description = "店铺id") Long shopId,
                              @Parameter(description = "评价内容") String evaluateMessage,
                              @Parameter(description = "评级 1:1星 2:2星 3:3星 4:4星 5:5星") Integer satisfactionFlag,
                              @Parameter(description = "评价图片") String evaluateImg,
                              @Parameter(description = "订单id")Long orderId) {
        return sysEvaluateService.appEvaluate(userId, shopId, evaluateMessage, satisfactionFlag, evaluateImg,orderId);
    }



}
