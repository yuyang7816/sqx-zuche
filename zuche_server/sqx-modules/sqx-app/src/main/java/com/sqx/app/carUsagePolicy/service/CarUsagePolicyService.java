package com.sqx.app.carUsagePolicy.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyInfoBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyPageBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicySaveBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyUpdateBo;
import com.sqx.app.carUsagePolicy.domain.vo.CarUsagePolicyVo;

import java.util.List;

/**
 * 用车规则 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-02-25 10:37:00
 */
public interface CarUsagePolicyService {

    void saveInfo(CarUsagePolicySaveBo carUsagePolicySaveBo);

    IPage<CarUsagePolicyVo> pageInfo(CarUsagePolicyPageBo carUsagePolicyPageBo);

    CarUsagePolicyVo info(CarUsagePolicyInfoBo carUsagePolicyInfoBo);

    void updateInfo(CarUsagePolicyUpdateBo carUsagePolicyUpdateBo);

    void delete(CarUsagePolicyInfoBo carUsagePolicyInfoBo);

    List<CarUsagePolicyVo> list();

}
