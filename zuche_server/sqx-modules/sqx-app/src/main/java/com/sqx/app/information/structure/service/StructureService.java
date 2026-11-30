package com.sqx.app.information.structure.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.structure.domain.bo.StructureInfoBo;
import com.sqx.app.information.structure.domain.bo.StructurePageBo;
import com.sqx.app.information.structure.domain.bo.StructureSaveBo;
import com.sqx.app.information.structure.domain.bo.StructureUpdateBo;
import com.sqx.app.information.structure.domain.vo.StructureInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/13
 */
public interface StructureService {
    Result<Void> save(StructureSaveBo structureSaveBo);

    Result<IPage<StructureInfoVo>> page(StructurePageBo structurePageBo);

    Result<StructureInfoVo> info(StructureInfoBo structureInfoBo);

    Result<Void> update(StructureUpdateBo structureUpdateBo);

    Result<Void> delete(StructureInfoBo structureInfoBo);
}
