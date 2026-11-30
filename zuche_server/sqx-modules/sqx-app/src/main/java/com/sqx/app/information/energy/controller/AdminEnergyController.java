package com.sqx.app.information.energy.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.energy.domain.bo.EnergyInfoBo;
import com.sqx.app.information.energy.domain.bo.EnergyPageBo;
import com.sqx.app.information.energy.domain.bo.EnergySaveBo;
import com.sqx.app.information.energy.domain.bo.EnergyUpdateBo;
import com.sqx.app.information.energy.domain.vo.EnergyInfoVo;
import com.sqx.app.information.energy.service.EnergyService;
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
 *
 * 车辆能源类型
 */
@Tag(name = "管理端-车辆能源类型", description = "管理端-车辆能源类型")
@RestController
@RequestMapping("admin/energy")
public class AdminEnergyController {
    @Resource
    private EnergyService energyService;

    /**
     * 保存车辆能源类型
     */
    @Operation(summary = "保存车辆能源类型")
    @PostMapping("save")
    public Result<Void> save(@RequestBody EnergySaveBo energySaveBo) {
        return energyService.save(energySaveBo);
    }

    /**
     * 车辆能源类型分页列表
     */
    @Operation(summary = "车辆能源类型分页列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = EnergyInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<EnergyInfoVo>> page(@RequestBody EnergyPageBo energyPageBo) {
        return energyService.page(energyPageBo);
    }

    /**
     * 车辆能源类型信息
     */
    @Operation(summary = "车辆能源类型信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = EnergyInfoVo.class)))
    @PostMapping("info")
    public Result<EnergyInfoVo> info (@RequestBody EnergyInfoBo energyInfoBo) {
        return energyService.info(energyInfoBo);
    }

    /**
     * 修改车辆能源类型
     */
    @Operation(summary = "修改车辆能源类型")
    @PostMapping("update")
    public Result<Void> update(@RequestBody EnergyUpdateBo energyUpdateBo) {
        return energyService.update(energyUpdateBo);
    }

    /**
     * 删除车辆能源类型
     */
    @Operation(summary = "删除车辆能源类型")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody EnergyInfoBo energyInfoBo) {
        return energyService.delete(energyInfoBo);
    }

}
