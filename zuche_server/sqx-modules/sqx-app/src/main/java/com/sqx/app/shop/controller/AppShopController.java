package com.sqx.app.shop.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.domain.CarShopIncomeDetail;
import com.sqx.app.shop.domain.bo.*;
import com.sqx.app.shop.domain.vo.CarShopInfoVo;
import com.sqx.app.shop.domain.vo.IndexDataVo;
import com.sqx.app.shop.domain.vo.ShopByModelGetVo;
import com.sqx.app.shop.domain.vo.ShopRevenueVo;
import com.sqx.app.shop.service.ShopService;
import com.sqx.app.sysEvaluate.domain.entity.SysEvaluate;
import com.sqx.app.sysEvaluate.service.SysEvaluateService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author chengming
 * @since 2024/9/11
 */
@Tag(name = "用户端-商户", description = "用户端-商户")
@RestController
@RequestMapping("/app/shop")
public class AppShopController {
    @Resource
    private ShopService shopService;

    @Resource
    private SysEvaluateService sysEvaluateService;

    /**
     * 商户入驻
     */
    @Login
    @Operation(summary = "商户入驻")
    @PostMapping("save")
    public Result<Void> save(@RequestAttribute Long userId, @RequestBody ShopSaveBo shopSaveBo) {
        shopSaveBo.setUserId(userId);
        return shopService.save(shopSaveBo);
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
     * 商户列表
     */
    @Operation(summary = "商户列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CarShopInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<CarShopInfoVo>> page(@RequestBody ShopPageBo shopPageBo) {
        return shopService.page(shopPageBo);
    }

    /**
     * 更新商户信息
     */
    @Login
    @Operation(summary = "更新商户信息")
    @PostMapping("update")
    public Result<Void> update(@RequestBody ShopUpdateBo shopUpdateBo) {
        return shopService.update(shopUpdateBo);
    }

    /**
     * 删除商户信息
     */
    @Login
    @Operation(summary = "删除商户信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody ShopInfoBo shopInfoBo) {
        return shopService.delete(shopInfoBo);
    }

    /**
     * 首页数据统计
     */
    @Login
    @Operation(summary = "首页数据统计")
    @ApiResponse(content = @Content(schema = @Schema(implementation = IndexDataVo.class)))
    @PostMapping("indexData")
    public Result<IndexDataVo> indexData(@RequestAttribute Long userId, @RequestBody IndexDataBo indexDataBo) {
        indexDataBo.setUserId(userId);
        return shopService.indexData(indexDataBo);
    }

    /**
     * 店铺收益统计
     */
    @Login
    @Operation(summary = "店铺收益统计")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ShopRevenueVo.class)))
    @PostMapping("revenue")
    public Result<ShopRevenueVo> revenue(@RequestAttribute Long userId, @RequestBody ShopRevenueBo shopRevenueBo) {
        shopRevenueBo.setUserId(userId);
        return shopService.revenue(shopRevenueBo);
    }

    @Login
    @Operation(summary = "用户的商户信息")
    @GetMapping("userShop")
    public Result<CarShop> userShop() {
        return shopService.userShop();
    }

    @Operation(summary = "根据车辆型号查询店铺信息")
    @GetMapping("getByModelId")
    public Result<List<ShopByModelGetVo>> getByModelId(@RequestParam("modelId") Long modelId,
                                                       @RequestParam(required = false)@Parameter(description = "是否上门取送：1是 2否")Integer isTake,
                                                       @RequestParam(required = false) @Parameter(description = "是否异地还车：1是 2否")Integer isBack) {
        List<ShopByModelGetVo> voList = shopService.getByModelId(modelId, isTake, isBack);
        return Result.success(voList);
    }

    @Operation(summary = "店铺查看自己的评论列表")
    @GetMapping("getEvaluateList")
    public Result getEvaluateList(@RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                  @RequestParam(required = false) @Parameter(description = "条数") Integer limit,
                                  @RequestParam(required = false) @Parameter(description = "店铺id")Long shopId) {
        return sysEvaluateService.getEvaluateList1(page, limit, shopId);
    }

    @Login
    @Operation(summary = "店铺收益明细分页")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CarShopIncomeDetail.class)))
    @PostMapping("incomePage")
    public Result<IPage<CarShopIncomeDetail>> incomePage(@RequestAttribute Long userId,
                                                         @RequestBody ShopIncomePageBo shopIncomePageBo) {
        shopIncomePageBo.setUserId(userId);
        return shopService.incomePage(shopIncomePageBo);
    }
}
