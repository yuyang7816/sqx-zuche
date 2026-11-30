package com.sqx.app.verifySheet.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.verifySheet.domain.bo.VerifySheetInfoBo;
import com.sqx.app.verifySheet.domain.bo.VerifySheetPageBo;
import com.sqx.app.verifySheet.domain.bo.VerifySheetSaveBo;
import com.sqx.app.verifySheet.domain.vo.VerifySheetInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/20
 */
public interface VerifySheetService {
    Result<Void> save(VerifySheetSaveBo verifySheetSaveBo);

    Result<IPage<VerifySheetInfoVo>> page(VerifySheetPageBo verifySheetPageBo);

    Result<VerifySheetInfoVo> info(VerifySheetInfoBo verifySheetInfoBo);
}
