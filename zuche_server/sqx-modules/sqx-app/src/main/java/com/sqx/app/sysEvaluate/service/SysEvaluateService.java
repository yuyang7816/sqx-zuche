package com.sqx.app.sysEvaluate.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.sysEvaluate.domain.entity.SysEvaluate;
import com.sqx.common.core.domain.Result;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/3/27 17:18
 */
public interface SysEvaluateService extends IService<SysEvaluate> {


    Result getEvaluateList(Integer page, Integer limit, SysEvaluate sysEvaluate);

    Result updateEvaluateState(SysEvaluate sysEvaluate);

    Result appEvaluate(Long userId, Long shopId, String evaluateMessage, Integer satisfactionFlag, String evaluateImg,Long orderId);

    Result getEvaluateList1(Integer page, Integer limit, Long shopId);
}
