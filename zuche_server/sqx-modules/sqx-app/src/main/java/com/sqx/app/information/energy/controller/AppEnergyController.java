package com.sqx.app.information.energy.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.energy.domain.bo.EnergyInfoBo;
import com.sqx.app.information.energy.domain.bo.EnergyPageBo;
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
 */
@Tag(name = "用户端-车辆能源类型", description = "用户端-车辆能源类型")
@RestController
@RequestMapping("app/energy")
public class AppEnergyController {
    @Resource
    private EnergyService energyService;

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
}
