package com.sqx.app.information.info.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.domain.bo.BookCarBo;
import com.sqx.app.information.info.domain.bo.InformationPageBo;
import com.sqx.app.information.info.domain.vo.BookCarVo;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;

import java.util.List;

/**
* @author Administrator
* @description 针对表【car_information(车辆信息)】的数据库操作Service
* @createDate 2024-09-13 13:49:22
*/
public interface ICarInformationService extends IService<CarInformation> {

    IPage<InformationInfoVo> getPage(Page<CarInformation> initPage, InformationPageBo informationPageBo);

    InformationInfoVo getInfo(Long informationId);

    IPage<BookCarVo> bookCarList(Page<CarInformation> page, BookCarBo bookCarBo);

    List<Long> listShopIdByModelId(Long modelId);
}
