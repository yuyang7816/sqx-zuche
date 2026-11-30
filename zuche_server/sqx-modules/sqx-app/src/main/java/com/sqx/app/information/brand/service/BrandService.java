package com.sqx.app.information.brand.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.brand.domain.bo.BrandInfoBo;
import com.sqx.app.information.brand.domain.bo.BrandPageBo;
import com.sqx.app.information.brand.domain.bo.BrandSaveBo;
import com.sqx.app.information.brand.domain.bo.BrandUpdateBo;
import com.sqx.app.information.brand.domain.vo.BrandInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/11
 */
public interface BrandService {
    Result<Void> save(BrandSaveBo brandSaveBo);

    Result<IPage<BrandInfoVo>> page(BrandPageBo brandPageBo);

    Result<BrandInfoVo> info(BrandInfoBo brandInfoBo);

    Result<Void> update(BrandUpdateBo brandUpdateBo);

    Result<Void> delete(BrandInfoBo brandInfoBo);
}
