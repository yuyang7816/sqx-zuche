package com.sqx.app.information.model.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.model.domain.bo.ModelInfoBo;
import com.sqx.app.information.model.domain.bo.ModelPageBo;
import com.sqx.app.information.model.domain.bo.ModelSaveBo;
import com.sqx.app.information.model.domain.bo.ModelUpdateBo;
import com.sqx.app.information.model.domain.vo.ModelInfoVo;
import com.sqx.app.information.model.service.ModelService;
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
 * @since 2024/9/11
 */
@Tag(name = "管理端-车辆型号", description = "管理端-车辆型号")
@RestController
@RequestMapping("admin/model")
public class AdminModelController {
    @Resource
    private ModelService modelService;

    /**
     * 保存车辆型号
     */
    @Operation(summary = "保存车辆型号")
    @PostMapping("save")
    public Result<Void> save(@RequestBody ModelSaveBo modelSaveBo) {
        return modelService.save(modelSaveBo);
    }

    /**
     * 车辆型号分页列表
     */
    @Operation(summary = "车辆型号分页列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ModelInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<ModelInfoVo>> page(@RequestBody ModelPageBo modelPageBo) {
        return modelService.page(modelPageBo);
    }

    /**
     * 车辆型号信息
     */
    @Operation(summary = "车辆型号信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ModelInfoVo.class)))
    @PostMapping("info")
    public Result<ModelInfoVo> info (@RequestBody ModelInfoBo modelInfoBo) {
        return modelService.info(modelInfoBo);
    }

    /**
     * 修改车辆型号信息
     */
    @Operation(summary = "修改车辆型号信息")
    @PostMapping("update")
    public Result<Void> update(@RequestBody ModelUpdateBo modelUpdateBo) {
        return modelService.update(modelUpdateBo);
    }

    /**
     * 删除车辆型号信息
     */
    @Operation(summary = "删除车辆型号信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody ModelInfoBo modelInfoBo) {
        return modelService.delete(modelInfoBo);
    }
}
