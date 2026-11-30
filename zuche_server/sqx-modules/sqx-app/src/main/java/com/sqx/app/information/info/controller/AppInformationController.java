package com.sqx.app.information.info.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.info.domain.bo.*;
import com.sqx.app.information.info.domain.vo.BookCarVo;
import com.sqx.app.information.info.domain.vo.CarNumVo;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.app.information.info.service.InformationService;
import com.sqx.app.shop.enums.ShopStatus;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/9/14
 */
@Tag(name = "用户端-车辆信息", description = "用户端-车辆信息")
@RestController
@RequestMapping("app/information")
public class AppInformationController {
    @Resource
    private InformationService informationService;

    /**
     * 保存车辆信息
     */
    @Operation(summary = "保存车辆信息")
    @PostMapping("save")
    public Result<Void> save(@RequestBody InformationSaveBo informationSaveBo) {
        return informationService.save(informationSaveBo);
    }

    /**
     * 车辆信息分页列表
     */
    @Operation(summary = "车辆信息分页列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = InformationInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<InformationInfoVo>> page(@RequestBody InformationPageBo informationPageBo) {
        // 用户浏览全平台车辆时，仅展示正常营业店铺；指定 shopId 时（店铺详情/商家自有列表）不过滤
        if (informationPageBo.getShopId() == null && informationPageBo.getShopStatus() == null) {
            informationPageBo.setShopStatus(ShopStatus.ENABLE.code());
        }
        return informationService.page(informationPageBo);
    }

    /**
     * 车辆信息
     */
    @Operation(summary = "车辆信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = InformationInfoVo.class)))
    @PostMapping("info")
    public Result<InformationInfoVo> info (@RequestBody InformationInfoBo informationInfoBo) {
        return informationService.info(informationInfoBo);
    }

    /**
     * 车辆信息更新
     */
    @Operation(summary = "车辆信息更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody InformationUpdateBo informationUpdateBo) {
        return informationService.update(informationUpdateBo);
    }

    /**
     * 删除车辆信息
     */
    @Operation(summary = "删除车辆信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody InformationInfoBo informationInfoBo) {
        return informationService.delete(informationInfoBo);
    }

    /**
     * 修改车辆状态
     */
    @Operation(summary = "修改车辆状态")
    @PostMapping("updateStatus")
    public Result<Void> updateStatus(@RequestBody InformationUpdateStatusBo informationUpdateStatusBo) {
        return informationService.updateStatus(informationUpdateStatusBo);
    }

    /**
     * 店铺车辆数统计
     */
    @Operation(summary = "店铺车辆数统计")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CarNumVo.class)))
    @PostMapping("getCarNum")
    public Result<CarNumVo> getCarNum(@RequestBody CarNumBo carNumBo) {
        return informationService.getCarNum(carNumBo);
    }

    /**
     * 订车查询
     */
    @Operation(summary = "订车查询")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BookCarVo.class)))
    @PostMapping("bookCarList")
    public Result<IPage<BookCarVo>> bookCarList(@RequestBody BookCarBo bookCarBo) {
        return informationService.bookCarList(bookCarBo);
    }
}
