package com.sqx.app.carUsagePolicy.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyInfoBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyPageBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicySaveBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyUpdateBo;
import com.sqx.app.carUsagePolicy.domain.vo.CarUsagePolicyVo;
import com.sqx.app.carUsagePolicy.service.CarUsagePolicyService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 用车规则 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-02-25 10:37:00
 */
@Tag(name = "用户端-用车规则", description = "用户端-用车规则")
@RestController
@RequestMapping("/app/carUsagePolicy")
public class AppCarUsagePolicyController {

    @Resource
    private CarUsagePolicyService carUsagePolicyService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated CarUsagePolicySaveBo carUsagePolicySaveBo) {
        carUsagePolicyService.saveInfo(carUsagePolicySaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CarUsagePolicyVo.class)))
    @PostMapping("page")
    public Result<IPage<CarUsagePolicyVo>> page(@RequestBody @Validated CarUsagePolicyPageBo carUsagePolicyPageBo) {
        IPage<CarUsagePolicyVo> voIPage = carUsagePolicyService.pageInfo(carUsagePolicyPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = CarUsagePolicyVo.class)))
    @PostMapping("info")
    public Result<CarUsagePolicyVo> info(@RequestBody @Validated CarUsagePolicyInfoBo carUsagePolicyInfoBo) {
        CarUsagePolicyVo vo = carUsagePolicyService.info(carUsagePolicyInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated CarUsagePolicyUpdateBo carUsagePolicyUpdateBo) {
        carUsagePolicyService.updateInfo(carUsagePolicyUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated CarUsagePolicyInfoBo carUsagePolicyInfoBo) {
        carUsagePolicyService.delete(carUsagePolicyInfoBo);
        return Result.success();
    }

    @Operation(summary = "列表(不分页)")
    @GetMapping("list")
    public Result<List<CarUsagePolicyVo>> list() {
        List<CarUsagePolicyVo> voList = carUsagePolicyService.list();
        return Result.success(voList);
    }
}
