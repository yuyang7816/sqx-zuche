package com.sqx.app.information.lightType.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.lightType.domain.bo.LightTypeInfoBo;
import com.sqx.app.information.lightType.domain.bo.LightTypePageBo;
import com.sqx.app.information.lightType.domain.vo.LightTypeInfoVo;
import com.sqx.app.information.lightType.service.LightTypeService;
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
@Tag(name = "用户端-远/近光灯类型", description = "用户端-远/近光灯类型")
@RestController
@RequestMapping("app/lightType")
public class AppLightTypeController {
    @Resource
    private LightTypeService lightTypeService;

    /**
     * 远/近光灯类型分页列表
     */
    @Operation(summary = "远/近光灯类型分页列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = LightTypeInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<LightTypeInfoVo>> page(@RequestBody LightTypePageBo lightTypePageBo) {
        return lightTypeService.page(lightTypePageBo);
    }

    /**
     * 远/近光灯类型信息
     */
    @Operation(summary = "远/近光灯类型信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = LightTypeInfoVo.class)))
    @PostMapping("info")
    public Result<LightTypeInfoVo> info (@RequestBody LightTypeInfoBo lightTypeInfoBo) {
        return lightTypeService.info(lightTypeInfoBo);
    }
}
