package com.sqx.app.sysComplaint.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.sysComplaint.domain.entity.IllegalType;
import com.sqx.common.core.domain.Result;

public interface IllegalTypeService extends IService<IllegalType> {

    Result selectIllegalTypeList();

    Result selectIllegalTypePage(Integer page, Integer limit,IllegalType illegalType);

    Result insertIllegalType(IllegalType illegalType);

    Result updateIllegalType(IllegalType illegalType);

    Result deleteIllegalType(Long id);
}
