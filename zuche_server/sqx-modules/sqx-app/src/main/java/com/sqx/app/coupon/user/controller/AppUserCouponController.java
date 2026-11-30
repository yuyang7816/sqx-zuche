package com.sqx.app.coupon.user.controller;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.coupon.user.db.mapper.UserCouponMapper;
import com.sqx.app.coupon.user.domain.bo.UserCouponInfoBo;
import com.sqx.app.coupon.user.domain.bo.UserCouponPageBo;
import com.sqx.app.coupon.user.domain.bo.UserCouponReceiveBo;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.coupon.user.domain.vo.UserCouponVo;
import com.sqx.app.coupon.user.service.UserCouponService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 用户优惠券表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
@Tag(name = "用户端-用户优惠券表", description = "用户端-用户优惠券表")
@RestController
@RequestMapping("/app/userCoupon")
public class AppUserCouponController {

    @Resource
    private UserCouponService userCouponService;

    @Resource
    private UserCouponMapper userCouponMapper;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserCouponVo.class)))
    @PostMapping("page")
    public Result<IPage<UserCouponVo>> page(@RequestBody @Validated UserCouponPageBo userCouponPageBo) {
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

    @Login
    @Operation(summary = "领取优惠券")
    @PostMapping("receive")
    public Result<Void> receive(@RequestBody @Validated UserCouponReceiveBo userCouponReceiveBo) {
        userCouponService.receive(userCouponReceiveBo);
        return Result.success();
    }

    @Login
    @Operation(summary = "积分兑换优惠券")
    @PostMapping("integralExchange")
    public Result integralExchange(@RequestBody UserCoupon userCoupon, @RequestAttribute Long userId) {
        userCoupon.setUserId(userId);
        return userCouponService.integralExchange(userCoupon);
    }

    /**
     * 优惠券过期检测
     */
    @Scheduled(cron = "0/3 * * * * ?")
    public void userVipCheck() {
        // status = 1 且 expire_time < 当前时间  筛选已过期的优惠券
        UpdateWrapper<UserCoupon> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("status", 0)
                .lt("expire_time", LocalDateTime.now());
        updateWrapper.set("status", 2);
        int updateCount = userCouponMapper.update(null, updateWrapper);
        if (updateCount > 0) {
            System.out.println("定时任务：本次共有 " + updateCount + " 张优惠券已过期！");
        }
    }
}
