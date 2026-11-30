package com.sqx.app.information.info.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.domain.bo.BookCarBo;
import com.sqx.app.information.info.domain.bo.InformationPageBo;
import com.sqx.app.information.info.domain.vo.BookCarVo;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【car_information(车辆信息)】的数据库操作Mapper
* @createDate 2024-09-13 13:49:22
* @Entity com.sqx.domain.repository.entity.CarInformation
*/
public interface CarInformationMapper extends BaseMapper<CarInformation> {

    IPage<InformationInfoVo> getPage(Page<CarInformation> initPage, @Param("param") InformationPageBo informationPageBo);

    InformationInfoVo getInfo(@Param("informationId") Long informationId);

    IPage<BookCarVo> bookCarList(Page<CarInformation> page, @Param("bookCarBo") BookCarBo bookCarBo);

    List<Long> listShopIdByModelId(@Param("modelId") Long modelId);
}




