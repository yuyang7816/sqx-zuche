package com.sqx.app.sysComplaint.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.shop.domain.bo.ShopPageBo;
import com.sqx.app.shop.domain.vo.CarShopInfoVo;
import com.sqx.app.sysComplaint.domain.entity.SysComplaint;
import com.sqx.app.sysComplaint.service.ComplaintService;
import com.sqx.common.core.domain.Result;
import com.sqx.system.aspect.annotation.SysLog;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/3/27 16:59
 */
@RestController
@Slf4j
@Tag(name = "管理端-投诉管理")
@RequestMapping("/admin/complaint")
public class AdminComplaintController {

    @Resource
    private ComplaintService complaintService;

    /**
     * 商户列表
     */
    @Operation(summary = "查看全部投诉人的投诉")
    @GetMapping(value = "/findAllAppeal")
    public Result findAllAppeal(@RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                @RequestParam(required = false) @Parameter(description = "条数") Integer limit,
                                SysComplaint complaint) {
        return Result.success(complaintService.findAllAppeal(page, limit, complaint));
    }

    @Operation(summary = "审核用户投诉")
    @GetMapping(value = "/updateCustomerComplaint")
    public Result updateCustomerComplaint(@RequestParam(required = false) @Parameter(description = "投诉id") Long complaintId,
                                          @RequestParam(required = false) @Parameter(description = "本投诉状态（1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝）") Integer complaintState) {
        return complaintService.updateCustomerComplaint(complaintId, complaintState);
    }

    @Operation(summary = "是否通过被投诉人的申诉")
    @PostMapping(value = "/updateComplaintState")
    public Result updateComplaintState(@RequestBody SysComplaint sysComplaint) {
        return complaintService.updateComplaintState(sysComplaint);
    }


}
