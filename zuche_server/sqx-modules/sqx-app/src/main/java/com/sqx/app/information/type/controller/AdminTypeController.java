package com.sqx.app.information.type.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.type.domain.bo.TypeInfoBo;
import com.sqx.app.information.type.domain.bo.TypePageBo;
import com.sqx.app.information.type.domain.bo.TypeSaveBo;
import com.sqx.app.information.type.domain.bo.TypeUpdateBo;
import com.sqx.app.information.type.domain.vo.TypeInfoVo;
import com.sqx.app.information.type.service.TypeService;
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
@Tag(name = "管理端-车辆种类", description = "管理端-车辆种类")
@RestController
@RequestMapping("admin/type")
public class AdminTypeController {
    @Resource
    private TypeService typeService;

    /**
     * 保存车辆种类
     */
    @Operation(summary = "保存车辆种类")
    @PostMapping("save")
    public Result<Void> save(@RequestBody TypeSaveBo typeSaveBo) {
        return typeService.save(typeSaveBo);
    }

    /**
     * 车辆种类分页列表
     */
    @Operation(summary = "车辆种类分页列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = TypeInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<TypeInfoVo>> page(@RequestBody TypePageBo typePageBo) {
        return typeService.page(typePageBo);
    }

    /**
     * 车辆种类信息
     */
    @Operation(summary = "车辆种类信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = TypeInfoVo.class)))
    @PostMapping("info")
    public Result<TypeInfoVo> info (@RequestBody TypeInfoBo typeInfoBo) {
        return typeService.info(typeInfoBo);
    }

    /**
     * 修改车辆种类信息
     */
    @Operation(summary = "修改车辆种类信息")
    @PostMapping("update")
    public Result<Void> update(@RequestBody TypeUpdateBo typeUpdateBo) {
        return typeService.update(typeUpdateBo);
    }

    /**
     * 删除车辆种类信息
     */
    @Operation(summary = "删除车辆种类信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody TypeInfoBo typeInfoBo) {
        return typeService.delete(typeInfoBo);
    }
}
