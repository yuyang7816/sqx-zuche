package com.sqx.app.information.type.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.type.domain.bo.TypeInfoBo;
import com.sqx.app.information.type.domain.bo.TypePageBo;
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
@Tag(name = "用户端-车辆种类", description = "用户端-车辆种类")
@RestController
@RequestMapping("app/type")
public class AppTypeController {
    @Resource
    private TypeService typeService;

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
}
