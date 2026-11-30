package com.sqx.app.sysComplaint.controller;

import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.sysComplaint.domain.entity.SysComplaint;
import com.sqx.app.sysComplaint.service.ComplaintService;
import com.sqx.app.sysComplaint.service.IllegalTypeService;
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
 * @create： 2026/3/27 16:58
 */
@RestController
@Slf4j
@Tag(name = "用户端-投诉管理")
@RequestMapping("/app/complaint")
public class AppComplaintController {

    @Resource
    private ComplaintService complaintService;

    @Login
    @GetMapping(value = "/findAllComplaint")
    @Operation(summary = "被投诉人查看自己的所有被投诉")
    public Result findAllComplaint(@RequestAttribute Long userId,
                                   @RequestParam(required = false) @Parameter(description = "投诉类型id") Integer illegalId,
                                   @RequestParam(required = false) @Parameter(description = "本投诉状态（1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝）") Integer complaintState,
                                   @RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                   @RequestParam(required = false) @Parameter(description = "条数") Integer limit,
                                   @RequestParam(required = false) @Parameter(description = "用户名") String userName) {
        return complaintService.findAllComplaint(userId, illegalId, complaintState, page, limit, userName);
    }

    @Login
    @Operation(summary = "用户投诉")
    @PostMapping(value = "/insertComplaint")
    public Result insertComplaint(@RequestAttribute("userId") Long userId,
                                  @RequestBody SysComplaint sysComplaint) {
        sysComplaint.setUserId(userId);
        return complaintService.insertComplaint(sysComplaint);
    }

    @Login
    @GetMapping(value = "/findComplaint")
    @Operation(summary = "被投诉人查看被投诉内容")
    public Result findComplaint(@RequestAttribute Long userId,
                                @RequestParam(required = false) @Parameter(description = "投诉id") Long complaintId) {
        return complaintService.findComplaint(userId, complaintId);
    }

    @Login
    @PostMapping(value = "/appealIndent")
    @Operation(summary = "被投诉人提交申诉")
    public Result appealIndent(@RequestAttribute Long userId,
                               @RequestBody SysComplaint sysComplaint) {
        return complaintService.appealIndent(userId, sysComplaint);
    }

    @Login
    @Operation(summary = "用户获取投诉列表")
    @GetMapping(value = "/getUserComplaint")
    public Result getUserComplaint(@RequestAttribute("userId") Long userId,
                                   @RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                   @RequestParam(required = false) @Parameter(description = "条数") Integer limit,
                                   @RequestParam(required = false) @Parameter(description = "本投诉状态（1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝）") Integer complaintState,
                                   @RequestParam(required = false) @Parameter(description = "用户名") String userName) {
        return Result.success(complaintService.getUserComplaint(userId, page, limit, complaintState, userName));
    }


}
