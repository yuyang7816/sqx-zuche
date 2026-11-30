package com.sqx.app.sysComplaint.controller;

import com.sqx.app.sysComplaint.domain.entity.IllegalType;
import com.sqx.app.sysComplaint.service.IllegalTypeService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/adminerrand")
@Tag(name = "管理端-投诉类型")
public class IllegalTypeController {

    @Autowired
    private IllegalTypeService illegalTypeService;

    @Operation(summary = "查（不分页）的投诉类型列表")
    @GetMapping(value = "selectIllegalTypeList")
    public Result selectIllegalTypeList() {
        return illegalTypeService.selectIllegalTypeList();
    }

    @Operation(summary = "查（不分页）")
    @GetMapping(value = "selectIllegalTypePage")
    public Result selectIllegalTypePage(@RequestParam(required = false) @Parameter(description = "页码") Integer page,
                                        @RequestParam(required = false) @Parameter(description = "条数") Integer limit,
                                        IllegalType illegalType) {
        return illegalTypeService.selectIllegalTypePage(page, limit, illegalType);
    }

    @Operation(summary = "新增投诉类型")
    @PostMapping(value = "insertIllegalType")
    public Result insertIllegalType(@RequestBody IllegalType illegalType) {
        return illegalTypeService.insertIllegalType(illegalType);
    }

    @Operation(summary = "修改投诉类型")
    @PostMapping(value = "updateIllegalType")
    public Result updateIllegalType(@RequestBody IllegalType illegalType) {
        return illegalTypeService.updateIllegalType(illegalType);
    }

    @Operation(summary = "删除投诉类型")
    @GetMapping(value = "deleteIllegalType")
    public Result deleteIllegalType(@RequestParam(required = false) @Parameter(description = "投诉类型id") Long id) {
        return illegalTypeService.deleteIllegalType(id);
    }

}
