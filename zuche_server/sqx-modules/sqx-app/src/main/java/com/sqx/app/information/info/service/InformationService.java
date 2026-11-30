package com.sqx.app.information.info.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.information.info.domain.bo.*;
import com.sqx.app.information.info.domain.vo.BookCarVo;
import com.sqx.app.information.info.domain.vo.CarNumVo;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.common.core.domain.Result;

/**
 * @author chengming
 * @since 2024/9/13
 */
public interface InformationService {
    Result<Void> save(InformationSaveBo informationSaveBo);

    Result<IPage<InformationInfoVo>> page(InformationPageBo informationPageBo);

    Result<InformationInfoVo> info(InformationInfoBo informationInfoBo);

    Result<Void> update(InformationUpdateBo informationUpdateBo);

    Result<Void> delete(InformationInfoBo informationInfoBo);

    Result<Void> updateStatus(InformationUpdateStatusBo informationUpdateStatusBo);

    Result<CarNumVo> getCarNum(CarNumBo carNumBo);

    Result<IPage<BookCarVo>> bookCarList(BookCarBo bookCarBo);
}
