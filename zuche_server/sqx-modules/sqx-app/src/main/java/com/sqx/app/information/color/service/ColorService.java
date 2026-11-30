package com.sqx.app.information.color.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.color.domain.bo.ColorInfoBo;
import com.sqx.app.information.color.domain.bo.ColorPageBo;
import com.sqx.app.information.color.domain.bo.ColorSaveBo;
import com.sqx.app.information.color.domain.bo.ColorUpdateBo;
import com.sqx.app.information.color.domain.vo.ColorInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/12
 */
public interface ColorService {
    Result<Void> save(ColorSaveBo colorSaveBo);

    Result<ColorInfoVo> info(ColorInfoBo colorInfoBo);

    Result<IPage<ColorInfoVo>> page(ColorPageBo colorPageBo);

    Result<Void> update(ColorUpdateBo colorUpdateBo);

    Result<Void> delete(ColorInfoBo colorInfoBo);
}
