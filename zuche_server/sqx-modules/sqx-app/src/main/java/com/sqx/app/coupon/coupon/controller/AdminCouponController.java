package com.sqx.app.coupon.coupon.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.coupon.coupon.domain.bo.*;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;
import com.sqx.app.coupon.coupon.service.CouponService;
import com.sqx.common.core.domain.Result;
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
@Tag(name = "管理端-优惠券", description = "管理端-优惠券")
@RestController
@RequestMapping("/admin/coupon")
public class AdminCouponController {

    @Resource
    private CouponService couponService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated CouponSaveBo couponSaveBo) {
        couponService.saveInfo(couponSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CouponVo.class)))
    @PostMapping("page")
    public Result<IPage<CouponVo>> page(@RequestBody @Validated CouponPageBo couponPageBo) {
        IPage<CouponVo> voIPage = couponService.pageInfo(couponPageBo);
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

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated CouponUpdateBo couponUpdateBo) {
        couponService.updateInfo(couponUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated CouponInfoBo couponInfoBo) {
        couponService.delete(couponInfoBo);
        return Result.success();
    }

    @Operation(summary = "修改状态")
    @PostMapping("updateStatus")
    public Result<Void> updateStatus(@RequestBody @Validated CouponUpdateStatusBo couponUpdateStatusBo) {
        couponService.updateStatus(couponUpdateStatusBo);
        return Result.success();
    }
}
