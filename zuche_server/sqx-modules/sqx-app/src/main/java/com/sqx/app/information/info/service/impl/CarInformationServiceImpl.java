package com.sqx.app.information.info.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.domain.bo.BookCarBo;
import com.sqx.app.information.info.domain.bo.InformationPageBo;
import com.sqx.app.information.info.domain.vo.BookCarVo;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.app.information.info.mapper.CarInformationMapper;
import com.sqx.app.information.info.service.ICarInformationService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
* @author Administrator
* @description 针对表【car_information(车辆信息)】的数据库操作Service实现
* @createDate 2024-09-13 13:49:22
*/
@Service
public class CarInformationServiceImpl extends ServiceImpl<CarInformationMapper, CarInformation>
    implements ICarInformationService {
    @Resource
    private CarInformationMapper carInformationMapper;

    @Override
    public IPage<InformationInfoVo> getPage(Page<CarInformation> initPage, InformationPageBo informationPageBo) {
        return carInformationMapper.getPage(initPage, informationPageBo);
    }

    @Override
    public InformationInfoVo getInfo(Long informationId) {
        return carInformationMapper.getInfo(informationId);
    }

    @Override
    public IPage<BookCarVo> bookCarList(Page<CarInformation> page, BookCarBo bookCarBo) {
        return carInformationMapper.bookCarList(page, bookCarBo);
    }

    @Override
    public List<Long> listShopIdByModelId(Long modelId) {
        return this.baseMapper.listShopIdByModelId(modelId);
    }
}




