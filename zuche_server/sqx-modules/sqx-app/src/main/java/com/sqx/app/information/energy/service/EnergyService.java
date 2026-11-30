package com.sqx.app.information.energy.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.energy.domain.bo.EnergyInfoBo;
import com.sqx.app.information.energy.domain.bo.EnergyPageBo;
import com.sqx.app.information.energy.domain.bo.EnergySaveBo;
import com.sqx.app.information.energy.domain.bo.EnergyUpdateBo;
import com.sqx.app.information.energy.domain.vo.EnergyInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/13
 */
public interface EnergyService {
    Result<Void> save(EnergySaveBo energySaveBo);

    Result<IPage<EnergyInfoVo>> page(EnergyPageBo energyPageBo);

    Result<EnergyInfoVo> info(EnergyInfoBo energyInfoBo);

    Result<Void> update(EnergyUpdateBo energyUpdateBo);

    Result<Void> delete(EnergyInfoBo energyInfoBo);
}
