package com.sqx.app.verifySheet.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.verifySheet.domain.bo.VerifySheetInfoBo;
import com.sqx.app.verifySheet.domain.bo.VerifySheetPageBo;
import com.sqx.app.verifySheet.domain.bo.VerifySheetSaveBo;
import com.sqx.app.verifySheet.domain.vo.VerifySheetInfoVo;
import com.sqx.app.verifySheet.service.VerifySheetService;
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
 * @since 2024/9/20
 * 验车单
 */
@Tag(name = "用户端-验车单", description = "用户端-验车单")
@RestController
@RequestMapping("app/verifySheet")
public class AppVerifySheetController {
    @Resource
    private VerifySheetService verifySheetService;

    /**
     * 保存验车单
     */
    @Operation(summary = "保存验车单")
    @PostMapping("save")
    public Result<Void> save(@RequestBody VerifySheetSaveBo verifySheetSaveBo) {
        return verifySheetService.save(verifySheetSaveBo);
    }

    /**
     * 验车单列表
     */
    @Operation(summary = "验车单列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VerifySheetInfoVo.class)))
    @PostMapping("page")
    public Result<IPage<VerifySheetInfoVo>> page(@RequestBody VerifySheetPageBo verifySheetPageBo) {
        return verifySheetService.page(verifySheetPageBo);
    }

    /**
     * 验车单信息
     */
    @Operation(summary = "验车单信息")
    @PostMapping("info")
    public Result<VerifySheetInfoVo> info(@RequestBody VerifySheetInfoBo verifySheetInfoBo) {
        return verifySheetService.info(verifySheetInfoBo);
    }
}
