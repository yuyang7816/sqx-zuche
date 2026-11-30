package com.sqx.app.coupon.coupon.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.coupon.coupon.domain.bo.CouponInfoBo;
import com.sqx.app.coupon.coupon.domain.bo.CouponPageBo;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;
import com.sqx.app.coupon.coupon.service.CouponService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.shiro.utils.UserContextHolder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 优惠券 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
@Tag(name = "用户端-优惠券", description = "用户端-优惠券")
@RestController
@RequestMapping("/app/coupon")
public class AppCouponController {

    @Resource
    private CouponService couponService;

    /**
     * 列表
     */
    @Login
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CouponVo.class)))
    @PostMapping("page")
    public Result<IPage<CouponVo>> page(@RequestBody @Validated CouponPageBo couponPageBo) {
        couponPageBo.setUserId(UserContextHolder.getAppUserId());
        IPage<CouponVo> voIPage = couponService.pageInfo1(couponPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CouponVo.class)))
    @PostMapping("info")
    public Result<CouponVo> info(@RequestBody @Validated CouponInfoBo couponInfoBo) {
        CouponVo vo = couponService.info(couponInfoBo);
        return Result.success(vo);
    }
}
