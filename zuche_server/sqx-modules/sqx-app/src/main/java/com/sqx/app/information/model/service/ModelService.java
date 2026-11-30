package com.sqx.app.information.model.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.model.domain.bo.ModelInfoBo;
import com.sqx.app.information.model.domain.bo.ModelPageBo;
import com.sqx.app.information.model.domain.bo.ModelSaveBo;
import com.sqx.app.information.model.domain.bo.ModelUpdateBo;
import com.sqx.app.information.model.domain.vo.ModelInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/11
 */
public interface ModelService {
    Result<Void> save(ModelSaveBo modelSaveBo);

    Result<IPage<ModelInfoVo>> page(ModelPageBo modelPageBo);

    Result<ModelInfoVo> info(ModelInfoBo modelInfoBo);

    Result<Void> update(ModelUpdateBo modelUpdateBo);

    Result<Void> delete(ModelInfoBo modelInfoBo);
}
