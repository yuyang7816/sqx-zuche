package com.sqx.app.payDetails.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.payDetails.domain.bo.PayDetailsPageBo;
import com.sqx.app.payDetails.domain.vo.PayDetailsVo;
import com.sqx.app.payDetails.service.PayDetailsService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 用户支付详情 前端控制器
 *
 * @author sqx
 * @since 2025-02-19 15:47:10
 */
@Tag(name = "管理端-用户支付详情", description = "管理端-用户支付详情")
@RestController
@RequestMapping("/admin/payDetails")
public class AdminPayDetailsController {

    @Resource
    private PayDetailsService payDetailsService;

    @Operation(summary = "支付记录")
    @PostMapping("page")
    public Result<IPage<PayDetailsVo>> page(@RequestBody PayDetailsPageBo payDetailsPageBo) {
        IPage<PayDetailsVo> voIPage = payDetailsService.pageInfo(payDetailsPageBo);
        return Result.success(voIPage);
    }
}
