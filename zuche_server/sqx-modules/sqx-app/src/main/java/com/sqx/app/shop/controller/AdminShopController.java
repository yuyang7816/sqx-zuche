package com.sqx.app.shop.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.shop.domain.bo.*;
import com.sqx.app.shop.domain.vo.CarShopInfoVo;
import com.sqx.app.shop.domain.vo.IndexDataVo;
import com.sqx.app.shop.domain.vo.ShopRevenueVo;
import com.sqx.app.shop.service.ShopService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Tag(name = "管理端-商户", description = "管理端-商户")
@RestController
@RequestMapping("/admin/shop")
public class AdminShopController {
    @Resource
    private ShopService shopService;

    /**
     * 商户列表
     */
    @Operation(summary = "商户列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CarShopInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<CarShopInfoVo>> page(@RequestBody ShopPageBo shopPageBo) {
        return shopService.page(shopPageBo);
    }

    /**
     * 商户信息
     */
    @Operation(summary = "商户信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CarShopInfoVo.class)))
    @PostMapping("info")
    public Result<CarShopInfoVo> info(@RequestBody ShopInfoBo shopInfoBo) {
        return shopService.info(shopInfoBo);
    }

    /**
     * 更新商户信息
     */
    @Operation(summary = "更新商户信息")
    @PostMapping("update")
    public Result<Void> update(@RequestBody ShopUpdateBo shopUpdateBo) {
        return shopService.updateAdmin(shopUpdateBo);
    }

    /**
     * 删除商户信息
     */
    @Operation(summary = "删除商户信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody ShopInfoBo shopInfoBo) {
        return shopService.delete(shopInfoBo);
    }

    /**
     * 商户审核
     */
    @Operation(summary = "商户审核")
    @PostMapping("examine")
    public Result<Void> examine(@RequestBody ShopExamineBo shopExamineBo) {
        return shopService.examine(shopExamineBo);
    }


    /**
     * 首页数据统计
     */
    @Operation(summary = "首页数据统计")
    @ApiResponse(content = @Content(schema = @Schema(implementation = IndexDataVo.class)))
    @PostMapping("indexData")
    public Result<IndexDataVo> indexData(@RequestBody IndexDataBo indexDataBo) {
        return shopService.indexData(indexDataBo);
    }

    /**
     * 店铺收益统计
     */
    @Operation(summary = "店铺收益统计")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ShopRevenueVo.class)))
    @PostMapping("revenue")
    public Result<ShopRevenueVo> revenue(@RequestBody ShopRevenueBo shopRevenueBo) {
        return shopService.revenue(shopRevenueBo);
    }
}
