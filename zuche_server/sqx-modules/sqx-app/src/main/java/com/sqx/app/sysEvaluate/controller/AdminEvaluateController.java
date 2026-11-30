package com.sqx.app.sysEvaluate.controller;

import com.sqx.app.sysEvaluate.db.mapper.SysEvaluateMapper;
import com.sqx.app.sysEvaluate.domain.entity.SysEvaluate;
import com.sqx.app.sysEvaluate.service.SysEvaluateService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/3/27 17:21
 */
@RestController
@Slf4j
@Tag(name = "管理端-评价管理")
@RequestMapping("/admin/evaluate")
public class AdminEvaluateController {

    @Resource
    private SysEvaluateService sysEvaluateService;

    @Resource
    private SysEvaluateMapper sysEvaluateMapper;

    @Operation(summary = "查看评价列表")
    @GetMapping(value = "/getEvaluateList")
    public Result getEvaluateList(@RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                  @RequestParam(required = false) @Parameter(description = "条数") Integer limit,
                                  SysEvaluate sysEvaluate) {
        return sysEvaluateService.getEvaluateList(page, limit, sysEvaluate);
    }

    @Operation(summary = "审核评价订单")
    @PostMapping(value = "/updateEvaluateState")
    public Result updateEvaluateState(SysEvaluate sysEvaluate) {
        return sysEvaluateService.updateEvaluateState(sysEvaluate);
    }

    @PostMapping("/deleteComment")
    @Operation(summary = "删除评论")
    public Result deleteComment(@RequestParam(required = false) @Parameter(description = "评论id") Long evaluateId) {
        int result = sysEvaluateMapper.deleteById(evaluateId);
        if (result > 0) {
            return Result.success();
        } else {
            return Result.failed();
        }
    }
}
