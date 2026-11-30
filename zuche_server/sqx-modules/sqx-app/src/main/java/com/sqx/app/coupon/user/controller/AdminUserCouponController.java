package com.sqx.app.coupon.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.coupon.user.domain.bo.*;
import com.sqx.app.coupon.user.domain.vo.UserCouponVo;
import com.sqx.app.coupon.user.service.UserCouponService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.utils.UserContextHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 用户优惠券表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
@Tag(name = "管理端-用户优惠券表", description = "管理端-用户优惠券表")
@RestController
@RequestMapping("/admin/userCoupon")
public class AdminUserCouponController {

    @Resource
    private UserCouponService userCouponService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated UserCouponSaveBo userCouponSaveBo) {
        userCouponService.saveInfo(userCouponSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Login
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCouponVo.class)))
    @PostMapping("page")
    public Result<IPage<UserCouponVo>> page(@RequestBody @Validated UserCouponPageBo userCouponPageBo) {
        userCouponPageBo.setUserId(UserContextHolder.getAppUserId());
        IPage<UserCouponVo> voIPage = userCouponService.pageInfo(userCouponPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCouponVo.class)))
    @PostMapping("info")
    public Result<UserCouponVo> info(@RequestBody @Validated UserCouponInfoBo userCouponInfoBo) {
        UserCouponVo vo = userCouponService.info(userCouponInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated UserCouponUpdateBo userCouponUpdateBo) {
        userCouponService.updateInfo(userCouponUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated UserCouponInfoBo userCouponInfoBo) {
        userCouponService.delete(userCouponInfoBo);
        return Result.success();
    }

    @Operation(summary = "修改状态")
    @PostMapping("updateStatus")
    public Result<Void> updateStatus(@RequestBody @Validated UserCouponUpdateStatusBo userCouponUpdateStatusBo) {
        userCouponService.updateStatus(userCouponUpdateStatusBo);
        return Result.success();
    }

    @Operation(summary = "赠送用户优惠券")
    @PostMapping(value = "giveUserCoupon")
    public Result giveUserCoupon(@RequestBody UserCouponSendBo userCouponSendBo) {
        return userCouponService.giveUserCoupon(userCouponSendBo);
    }
}
