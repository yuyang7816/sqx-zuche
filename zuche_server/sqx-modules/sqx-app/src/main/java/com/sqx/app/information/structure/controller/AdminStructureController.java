package com.sqx.app.information.structure.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.structure.domain.bo.StructureInfoBo;
import com.sqx.app.information.structure.domain.bo.StructurePageBo;
import com.sqx.app.information.structure.domain.bo.StructureSaveBo;
import com.sqx.app.information.structure.domain.bo.StructureUpdateBo;
import com.sqx.app.information.structure.domain.vo.StructureInfoVo;
import com.sqx.app.information.structure.service.StructureService;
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
@Tag(name = "管理端-车辆结构", description = "管理端-车辆结构")
@RestController
@RequestMapping("admin/structure")
public class AdminStructureController {
    @Resource
    private StructureService structureService;

    /**
     * 保存车辆结构
     */
    @Operation(summary = "保存车辆结构")
    @PostMapping("save")
    public Result<Void> save(@RequestBody StructureSaveBo structureSaveBo) {
        return structureService.save(structureSaveBo);
    }

    /**
     * 车辆结构分页列表
     */
    @Operation(summary = "车辆结构分页列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = StructureInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<StructureInfoVo>> page(@RequestBody StructurePageBo structurePageBo) {
        return structureService.page(structurePageBo);
    }

    /**
     * 车辆结构信息
     */
    @Operation(summary = "车辆结构信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = StructureInfoVo.class)))
    @PostMapping("info")
    public Result<StructureInfoVo> info (@RequestBody StructureInfoBo structureInfoBo) {
        return structureService.info(structureInfoBo);
    }

    /**
     * 修改车辆结构信息
     */
    @Operation(summary = "修改车辆结构信息")
    @PostMapping("update")
    public Result<Void> update(@RequestBody StructureUpdateBo structureUpdateBo) {
        return structureService.update(structureUpdateBo);
    }

    /**
     * 删除车辆结构信息
     */
    @Operation(summary = "删除车辆结构信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody StructureInfoBo structureInfoBo) {
        return structureService.delete(structureInfoBo);
    }
}
