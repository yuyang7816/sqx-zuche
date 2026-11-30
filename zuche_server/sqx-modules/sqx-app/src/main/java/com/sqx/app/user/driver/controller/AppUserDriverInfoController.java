package com.sqx.app.user.driver.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.user.driver.domain.bo.*;
import com.sqx.app.user.driver.domain.vo.UserDriverInfoVo;
import com.sqx.app.user.driver.service.UserDriverInfoService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 用车人信息 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 14:26:59
 */
@Tag(name = "用户端-用车人信息", description = "用户端-用车人信息")
@RestController
@RequestMapping("/app/userDriverInfo")
public class AppUserDriverInfoController {

    @Resource
    private UserDriverInfoService userDriverInfoService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated UserDriverInfoSaveBo userDriverInfoSaveBo) {
        userDriverInfoService.saveInfo(userDriverInfoSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserDriverInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<UserDriverInfoVo>> page(@RequestBody @Validated UserDriverInfoPageBo userDriverInfoPageBo) {
        IPage<UserDriverInfoVo> voIPage = userDriverInfoService.pageInfo(userDriverInfoPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserDriverInfoVo.class)))
    @PostMapping("info")
    public Result<UserDriverInfoVo> info(@RequestBody @Validated UserDriverInfoInfoBo userDriverInfoInfoBo) {
        UserDriverInfoVo vo = userDriverInfoService.info(userDriverInfoInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated UserDriverInfoUpdateBo userDriverInfoUpdateBo) {
        userDriverInfoService.updateInfo(userDriverInfoUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated UserDriverInfoInfoBo userDriverInfoInfoBo) {
        userDriverInfoService.delete(userDriverInfoInfoBo);
        return Result.success();
    }

    @Operation(summary = "修改默认用车人")
    @PostMapping("updateDefault")
    public Result<Void> updateDefault(@RequestBody @Validated UserDriverInfoUpdateDefaultBo userDriverInfoUpdateDefaultBo) {
        userDriverInfoService.updateDefault(userDriverInfoUpdateDefaultBo);
        return Result.success();
    }
}
