package com.sqx.app.user.address.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.user.address.domain.bo.*;
import com.sqx.app.user.address.domain.vo.UserAddressVo;
import com.sqx.app.user.address.service.UserAddressService;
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
 * 用户地址 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 10:12:21
 */
@Tag(name = "用户端-用户地址", description = "用户端-用户地址")
@RestController
@RequestMapping("/app/userAddress")
public class AppUserAddressController {

    @Resource
    private UserAddressService userAddressService;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated UserAddressSaveBo userAddressSaveBo) {
        userAddressService.saveInfo(userAddressSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserAddressVo.class)))
    @PostMapping("page")
    public Result<IPage<UserAddressVo>> page(@RequestBody @Validated UserAddressPageBo userAddressPageBo) {
        IPage<UserAddressVo> voIPage = userAddressService.pageInfo(userAddressPageBo);
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = UserAddressVo.class)))
    @PostMapping("info")
    public Result<UserAddressVo> info(@RequestBody @Validated UserAddressInfoBo userAddressInfoBo) {
        UserAddressVo vo = userAddressService.info(userAddressInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated UserAddressUpdateBo userAddressUpdateBo) {
        userAddressService.updateInfo(userAddressUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated UserAddressInfoBo userAddressInfoBo) {
        userAddressService.delete(userAddressInfoBo);
        return Result.success();
    }

    @Operation(summary = "修改默认地址")
    @PostMapping("updateDefaultAddress")
    public Result<Void> updateDefaultAddress(@RequestBody @Validated UserAddressUpdateDefaultBo userAddressUpdateDefaultBo) {
        userAddressService.updateDefaultAddress(userAddressUpdateDefaultBo);
        return Result.success();
    }
}
