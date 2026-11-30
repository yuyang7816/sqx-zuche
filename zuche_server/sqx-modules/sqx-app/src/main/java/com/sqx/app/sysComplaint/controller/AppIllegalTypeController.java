package com.sqx.app.sysComplaint.controller;

import com.sqx.app.sysComplaint.service.IllegalTypeService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app/illegalType")
@Tag(name = "用户端-投诉类型")
public class AppIllegalTypeController {

    @Autowired
    private IllegalTypeService illegalTypeService;

    @Operation(summary = "查（不分页）投诉类型")
    @GetMapping(value = "selectIllegalTypeList")
    public Result selectIllegalTypeList(){
        return illegalTypeService.selectIllegalTypeList();
    }

}
