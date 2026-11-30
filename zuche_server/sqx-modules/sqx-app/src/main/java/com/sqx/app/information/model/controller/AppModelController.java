package com.sqx.app.information.model.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.model.domain.bo.ModelInfoBo;
import com.sqx.app.information.model.domain.bo.ModelPageBo;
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
@Tag(name = "用户端-车辆型号", description = "用户端-车辆型号")
@RestController
@RequestMapping("app/model")
public class AppModelController {
    @Resource
    private ModelService modelService;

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
}
