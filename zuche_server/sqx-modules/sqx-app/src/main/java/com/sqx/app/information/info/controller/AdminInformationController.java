package com.sqx.app.information.info.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.info.domain.bo.*;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.app.information.info.service.InformationService;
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
 * @since 2024/9/13
 */
@Tag(name = "管理端-车辆信息", description = "管理端-车辆信息")
@RestController
@RequestMapping("admin/information")
public class AdminInformationController {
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
}
