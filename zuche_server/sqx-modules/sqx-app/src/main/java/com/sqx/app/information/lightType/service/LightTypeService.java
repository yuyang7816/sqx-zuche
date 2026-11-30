package com.sqx.app.information.lightType.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.lightType.domain.bo.LightTypeInfoBo;
import com.sqx.app.information.lightType.domain.bo.LightTypePageBo;
import com.sqx.app.information.lightType.domain.bo.LightTypeSaveBo;
import com.sqx.app.information.lightType.domain.bo.LightTypeUpdateBo;
import com.sqx.app.information.lightType.domain.vo.LightTypeInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/13
 */
public interface LightTypeService {
    Result<Void> save(LightTypeSaveBo lightTypeSaveBo);

    Result<IPage<LightTypeInfoVo>> page(LightTypePageBo lightTypePageBo);

    Result<LightTypeInfoVo> info(LightTypeInfoBo lightTypeInfoBo);

    Result<Void> update(LightTypeUpdateBo lightTypeUpdateBo);

    Result<Void> delete(LightTypeInfoBo lightTypeInfoBo);
}
