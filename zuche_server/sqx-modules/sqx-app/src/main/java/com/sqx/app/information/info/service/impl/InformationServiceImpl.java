package com.sqx.app.information.info.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.info.domain.CarInformation;
import com.sqx.app.information.info.domain.bo.*;
import com.sqx.app.information.info.domain.vo.BookCarVo;
import com.sqx.app.information.info.domain.vo.CarNumVo;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.app.information.info.enums.CarStatus;
import com.sqx.app.information.info.service.ICarInformationService;
import com.sqx.app.information.info.service.InformationService;
import com.sqx.app.utils.CommaSeparatedStringToListConverter;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Service
public class InformationServiceImpl implements InformationService {
    @Resource
    private ICarInformationService carInformationService;

    @Override
    public Result<Void> save(InformationSaveBo informationSaveBo) {
        if (checkInformationExistByLicencePlate(informationSaveBo.getLicencePlate())) {
            throw new SqxException("ERROR_50006");
        }

        CarInformation carInformation = new CarInformation();
        BeanUtils.copyProperties(informationSaveBo, carInformation);
        carInformation.setStatus(CarStatus.ENABLE.code());

        carInformationService.save(carInformation);
        return Result.success();
    }

    @Override
    public Result<IPage<InformationInfoVo>> page(InformationPageBo informationPageBo) {
        Page<CarInformation> initPage = PageUtil.initPage(informationPageBo.getPage(), informationPageBo.getLimit());

        IPage<InformationInfoVo> informationIPage = carInformationService.getPage(initPage, informationPageBo);
        if (CollectionUtils.isNotEmpty(informationIPage.getRecords())) {
            for (InformationInfoVo vo : informationIPage.getRecords()) {
                vo.setSlideshowList(CommaSeparatedStringToListConverter.convert(vo.getSlideshow()));
            }
        }

        return Result.success(informationIPage);
    }

    @Override
    public Result<InformationInfoVo> info(InformationInfoBo informationInfoBo) {
        InformationInfoVo vo = carInformationService.getInfo(informationInfoBo.getInformationId());
        if (Objects.isNull(vo)) {
            throw new SqxException("ERROR_50002");
        }

        vo.setSlideshowList(CommaSeparatedStringToListConverter.convert(vo.getSlideshow()));
        return Result.success(vo);
    }

    @Override
    public Result<Void> update(InformationUpdateBo informationUpdateBo) {
        if (!checkInformationExistById(informationUpdateBo.getInformationId())) {
            throw new SqxException("ERROR_50002");
        }

        if (checkInformationExistByLicencePlateExcludeSelf(informationUpdateBo.getInformationId(), informationUpdateBo.getLicencePlate())) {
            throw new SqxException("ERROR_50006");
        }

        UpdateWrapper<CarInformation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarInformation::getId,informationUpdateBo.getInformationId())
                .set(Objects.nonNull(informationUpdateBo.getShopId()), CarInformation::getShopId, informationUpdateBo.getShopId())
                .set(Objects.nonNull(informationUpdateBo.getBrandId()), CarInformation::getBrandId, informationUpdateBo.getBrandId())
                .set(Objects.nonNull(informationUpdateBo.getModelId()), CarInformation::getModelId, informationUpdateBo.getModelId())
                .set(Objects.nonNull(informationUpdateBo.getTypeId()), CarInformation::getTypeId, informationUpdateBo.getTypeId())
                .set(StringUtils.isNotBlank(informationUpdateBo.getLicencePlate()), CarInformation::getLicencePlate, informationUpdateBo.getLicencePlate())
                .set(Objects.nonNull(informationUpdateBo.getColorId()), CarInformation::getColorId, informationUpdateBo.getColorId())
                .set(Objects.nonNull(informationUpdateBo.getEnergyId()), CarInformation::getEnergyId, informationUpdateBo.getEnergyId())
                .set(Objects.nonNull(informationUpdateBo.getStructureId()), CarInformation::getStructureId, informationUpdateBo.getStructureId())
                .set(Objects.nonNull(informationUpdateBo.getSeatNum()), CarInformation::getSeatNum, informationUpdateBo.getSeatNum())
                .set(StringUtils.isNotBlank(informationUpdateBo.getGearbox()), CarInformation::getGearbox, informationUpdateBo.getGearbox())
                .set(Objects.nonNull(informationUpdateBo.getLightTypeId()), CarInformation::getLightTypeId, informationUpdateBo.getLightTypeId())
                .set(Objects.nonNull(informationUpdateBo.getBluetooth()), CarInformation::getBluetooth, informationUpdateBo.getBluetooth())
                .set(StringUtils.isNotBlank(informationUpdateBo.getChargingPort()), CarInformation::getChargingPort, informationUpdateBo.getChargingPort())
                .set(StringUtils.isNotBlank(informationUpdateBo.getFuelOil()), CarInformation::getFuelOil, informationUpdateBo.getFuelOil())
                .set(StringUtils.isNotBlank(informationUpdateBo.getSeatName()), CarInformation::getSeatName, informationUpdateBo.getSeatName())
                .set(Objects.nonNull(informationUpdateBo.getSkylight()), CarInformation::getSkylight, informationUpdateBo.getSkylight())
                .set(StringUtils.isNotBlank(informationUpdateBo.getCover()), CarInformation::getCover, informationUpdateBo.getCover())
                .set(StringUtils.isNotBlank(informationUpdateBo.getSlideshow()), CarInformation::getSlideshow, informationUpdateBo.getSlideshow())
                .set(StringUtils.isNotBlank(informationUpdateBo.getTankCapacity()), CarInformation::getTankCapacity, informationUpdateBo.getTankCapacity())
                .set(StringUtils.isNotBlank(informationUpdateBo.getPrice()), CarInformation::getPrice, informationUpdateBo.getPrice())
                .set(Objects.nonNull(informationUpdateBo.getDepositPrice()), CarInformation::getDepositPrice, informationUpdateBo.getDepositPrice())
                .set(Objects.nonNull(informationUpdateBo.getViolationRuleDepositPrice()), CarInformation::getViolationRuleDepositPrice, informationUpdateBo.getViolationRuleDepositPrice());
        carInformationService.update(new CarInformation(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result<Void> delete(InformationInfoBo informationInfoBo) {
        if (!checkInformationExistById(informationInfoBo.getInformationId())) {
            throw new SqxException("ERROR_50002");
        }

        carInformationService.removeById(informationInfoBo.getInformationId());
        return Result.success();
    }

    @Override
    public Result<Void> updateStatus(InformationUpdateStatusBo informationUpdateStatusBo) {
        if (!checkInformationExistById(informationUpdateStatusBo.getInformationId())) {
            throw new SqxException("ERROR_50002");
        }

        UpdateWrapper<CarInformation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarInformation::getId, informationUpdateStatusBo.getInformationId())
                .set(CarInformation::getStatus, informationUpdateStatusBo.getStatus());

        carInformationService.update(new CarInformation(), updateWrapper);
        return Result.success();
    }

    @Override
    public Result<CarNumVo> getCarNum(CarNumBo carNumBo) {
        CarNumVo vo = new CarNumVo();
        vo.setAllNum(0L);
        vo.setSurplusNum(0L);

        QueryWrapper<CarInformation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .select(CarInformation::getId, CarInformation::getStatus)
                .eq(CarInformation::getShopId, carNumBo.getShopId());

        List<CarInformation> informationList = carInformationService.list();

        if (CollectionUtils.isNotEmpty(informationList)) {
            long surplusNum = informationList
                    .stream()
                    .filter(item -> Objects.equals(CarStatus.ENABLE.code(), item.getStatus()))
                    .count();

            vo.setAllNum((long) informationList.size());
            vo.setSurplusNum(surplusNum);
        }

        return Result.success(vo);
    }

    @Override
    public Result<IPage<BookCarVo>> bookCarList(BookCarBo bookCarBo) {
        Page<CarInformation> initPage = PageUtil.initPage(bookCarBo.getPage(), bookCarBo.getLimit());
        // 默认升序
        if (StringUtils.isBlank(bookCarBo.getSortOrder())) {
            bookCarBo.setSortOrder("asc");
        }

        IPage<BookCarVo> bookCarVoIPage = carInformationService.bookCarList(initPage, bookCarBo);

        return Result.success(bookCarVoIPage);
    }

    /**
     * 车辆信息是否存在
     * @param informationId 车辆信息Id
     */
    private boolean checkInformationExistById(Long informationId) {
        QueryWrapper<CarInformation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarInformation::getId, informationId);

        return carInformationService.exists(queryWrapper);
    }

    /**
     * 校验车牌号码是否存在
     * @param licencePlate 车牌号码
     */
    private boolean checkInformationExistByLicencePlate(String licencePlate) {
        QueryWrapper<CarInformation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarInformation::getLicencePlate, licencePlate);

        return carInformationService.exists(queryWrapper);
    }

    /**
     * 校验车牌号码是否存在 (排除自己)
     * @param informationId 车辆信息Id
     * @param licencePlate 车牌号码
     */
    private boolean checkInformationExistByLicencePlateExcludeSelf(Long informationId, String licencePlate) {
        QueryWrapper<CarInformation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .ne(CarInformation::getId, informationId)
                .eq(CarInformation::getLicencePlate, licencePlate);

        return carInformationService.exists(queryWrapper);
    }
}
