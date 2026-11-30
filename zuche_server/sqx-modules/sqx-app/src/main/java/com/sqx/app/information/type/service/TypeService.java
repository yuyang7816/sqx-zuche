package com.sqx.app.information.type.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.type.domain.bo.TypeInfoBo;
import com.sqx.app.information.type.domain.bo.TypePageBo;
import com.sqx.app.information.type.domain.bo.TypeSaveBo;
import com.sqx.app.information.type.domain.bo.TypeUpdateBo;
import com.sqx.app.information.type.domain.vo.TypeInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/13
 */
public interface TypeService {
    Result<Void> save(TypeSaveBo typeSaveBo);

    Result<IPage<TypeInfoVo>> page(TypePageBo typePageBo);

    Result<TypeInfoVo> info(TypeInfoBo typeInfoBo);

    Result<Void> update(TypeUpdateBo typeUpdateBo);

    Result<Void> delete(TypeInfoBo typeInfoBo);
}
