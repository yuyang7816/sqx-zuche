package com.sqx.app.information.color.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.color.domain.bo.ColorInfoBo;
import com.sqx.app.information.color.domain.bo.ColorPageBo;
import com.sqx.app.information.color.domain.vo.ColorInfoVo;
import com.sqx.app.information.color.service.ColorService;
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
 * @since 2024/9/12
 */
@Tag(name = "用户端-车辆颜色", description = "用户端-车辆颜色")
@RestController
@RequestMapping("/app/color")
public class AppColorController {
    @Resource
    private ColorService colorService;

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ColorInfoVo.class)))
    @PostMapping("info")
    public Result<ColorInfoVo> info(@RequestBody ColorInfoBo colorInfoBo) {
        return colorService.info(colorInfoBo);
    }

    /**
     * 分页列表
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = ColorInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<ColorInfoVo>> page(@RequestBody ColorPageBo colorPageBo) {
        return colorService.page(colorPageBo);
    }
}
