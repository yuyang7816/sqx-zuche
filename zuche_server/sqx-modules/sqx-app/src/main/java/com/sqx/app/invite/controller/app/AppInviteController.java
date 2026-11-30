package com.sqx.app.invite.controller.app;

import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.base.utils.SenInfoCheckUtil;
import com.sqx.common.core.domain.Result;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

/**
 * @author fang
 * @date 2020/7/9
 */
@Slf4j
@RestController
@Tag(name = "用户端-邀请收益")
@RequestMapping(value = "/app/invite")
public class AppInviteController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private SysConfigDao sysConfigDao;

    @Login
    @RequestMapping(value = "/selectInviteAndPoster", method = RequestMethod.GET)
    @Operation(summary = "查看我的邀请码和海报二维码")
    @ResponseBody
    public Result selectInviteAndPoster(@RequestAttribute Long userId) {
        UserEntity userEntity = userMapper.selectById(userId);
        SysConfigEntity one = sysConfigDao.queryByKey("sys_h5_domain");
        Map<String, Object> map = new HashMap<>();
        map.put("url", one.getParamValue());
        map.put("user", userEntity);
        return Result.success(map);
    }


    @GetMapping("/mpCreateQr")
    @Operation(summary = "小程序推广二维码")
    public void mpCreateQr(@RequestParam(required = false) @Parameter(description = "推广码") String invitationCode,
                           @RequestParam(required = false) @Parameter(description = "推广码(兼容前端传参)") String otherInviterCode,
                           @RequestParam(required = false) @Parameter(description = "页面") String page,
                           HttpServletResponse response) {
        // 兼容前端 otherInviterCode / invitationCode 两种传参
        String code = invitationCode;
        if (code == null || code.isEmpty()) {
            code = otherInviterCode;
        }
        // 微信小程序码 page 不能以 / 开头
        if (page != null && page.startsWith("/")) {
            page = page.substring(1);
        }
        if (page == null || page.isEmpty()) {
            page = "pages/index/index";
        }
        SenInfoCheckUtil.getImg(code, page, response);
    }


    @Login
    @Operation(summary = "用户推广信息")
    @GetMapping(value = "getExtensionData")
    public Result getExtensionData(@RequestAttribute("userId") Long userId) {
        return Result.success(userService.getExtensionData(userId));
    }

    @Login
    @Operation(summary = "获取推广用户列表")
    @GetMapping(value = "getExtensionList")
    public Result getExtensionList(@RequestAttribute("userId") Long userId,
                                   @RequestParam(required = false) @Parameter(description = "1 是一级用户  2是二级用户") Integer type,
                                   @RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                   @RequestParam(required = false) @Parameter(description = "条数") Integer limit) {
        return Result.success(userService.getExtensionList(userId, type, page, limit));
    }

    @Login
    @Operation(summary = "获取推广用户列表")
    @GetMapping(value = "getAuthExtensionList")
    public Result getAuthExtensionList(@RequestAttribute("userId") Long userId,
                                       @RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                       @RequestParam(required = false) @Parameter(description = "条数") Integer limit) {
        return Result.success(userService.getAuthExtensionList(userId, page, limit));
    }


    @Login
    @Operation(summary = "获取邀请的用户收益列表")
    @GetMapping(value = "getProfitList")
    public Result getProfitList(@RequestAttribute("userId") Long userId,
                                @RequestParam(required = false) @Parameter(description = "1 一级用户  2二级用户") Integer type,
                                @RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                @RequestParam(required = false) @Parameter(description = "条数") Integer limit) {
        return Result.success(userService.getProfitList(userId, type, page, limit));
    }

}