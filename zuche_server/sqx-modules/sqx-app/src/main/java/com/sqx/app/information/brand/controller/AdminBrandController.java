package com.sqx.app.information.brand.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.brand.domain.bo.BrandInfoBo;
import com.sqx.app.information.brand.domain.bo.BrandPageBo;
import com.sqx.app.information.brand.domain.bo.BrandSaveBo;
import com.sqx.app.information.brand.domain.bo.BrandUpdateBo;
import com.sqx.app.information.brand.domain.vo.BrandInfoVo;
import com.sqx.app.information.brand.service.BrandService;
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
@Tag(name = "管理端-车辆品牌", description = "管理端-车辆品牌")
@RestController
@RequestMapping("admin/brand")
public class AdminBrandController {
    @Resource
    private BrandService brandService;

    /**
     * 保存车辆品牌
     */
    @Operation(summary = "保存车辆品牌")
    @PostMapping("save")
    public Result<Void> save(@RequestBody BrandSaveBo brandSaveBo) {
        return brandService.save(brandSaveBo);
    }

    /**
     * 车辆品牌分页列表
     */
    @Operation(summary = "保存车辆品牌")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BrandInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<BrandInfoVo>> page(@RequestBody BrandPageBo brandPageBo) {
        return brandService.page(brandPageBo);
    }

    /**
     * 车辆品牌信息
     */
    @Operation(summary = "车辆品牌信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = BrandInfoVo.class)))
    @PostMapping("info")
    public Result<BrandInfoVo> info (@RequestBody BrandInfoBo brandInfoBo) {
        return brandService.info(brandInfoBo);
    }

    /**
     * 修改车辆品牌信息
     */
    @Operation(summary = "修改车辆品牌信息")
    @PostMapping("update")
    public Result<Void> update(@RequestBody BrandUpdateBo brandUpdateBo) {
        return brandService.update(brandUpdateBo);
    }

    /**
     * 删除车辆品牌信息
     */
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody BrandInfoBo brandInfoBo) {
        return brandService.delete(brandInfoBo);
    }
}
