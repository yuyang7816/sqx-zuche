package com.sqx.app.information.energy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.energy.db.service.ICarEnergyService;
import com.sqx.app.information.energy.domain.CarEnergy;
import com.sqx.app.information.energy.domain.bo.EnergyInfoBo;
import com.sqx.app.information.energy.domain.bo.EnergyPageBo;
import com.sqx.app.information.energy.domain.bo.EnergySaveBo;
import com.sqx.app.information.energy.domain.bo.EnergyUpdateBo;
import com.sqx.app.information.energy.domain.vo.EnergyInfoVo;
import com.sqx.app.information.energy.service.EnergyService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/9/13
 */
@Service
public class EnergyServiceImpl implements EnergyService {
    @Resource
    private ICarEnergyService carEnergyService;

    @Override
    public Result<Void> save(EnergySaveBo energySaveBo) {
        if (checkEnergyExistByName(energySaveBo.getEnergyName())) {
            throw new SqxException("ERROR_50005");
        }

        CarEnergy carEnergy = new CarEnergy();
        BeanUtils.copyProperties(energySaveBo, carEnergy);

        carEnergyService.save(carEnergy);
        return Result.success();
    }

    @Override
    public Result<IPage<EnergyInfoVo>> page(EnergyPageBo energyPageBo) {
        Page<CarEnergy> initPage = PageUtil.initPage(energyPageBo.getPage(), energyPageBo.getLimit());

        LambdaQueryWrapper<CarEnergy> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .like(StringUtils.isNotBlank(energyPageBo.getEnergyName()),CarEnergy::getEnergyName, energyPageBo.getEnergyName())
                .eq(StringUtils.isNotBlank(energyPageBo.getLanguageType()), CarEnergy::getLanguageType, energyPageBo.getLanguageType())
                .orderByDesc(CarEnergy::getCreateTime);

        IPage<CarEnergy> carEnergyIPage = carEnergyService.page(initPage, queryWrapper);
        List<EnergyInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(carEnergyIPage.getRecords())) {
            for (CarEnergy carEnergy : carEnergyIPage.getRecords()) {
                EnergyInfoVo vo = new EnergyInfoVo();
                BeanUtils.copyProperties(carEnergy, vo);

                voList.add(vo);
            }
        }

        IPage<EnergyInfoVo> voIPage = PageUtil.copyPage(carEnergyIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<EnergyInfoVo> info(EnergyInfoBo energyInfoBo) {
        CarEnergy carEnergy = carEnergyService.getById(energyInfoBo.getEnergyId());
        if (Objects.isNull(carEnergy)) {
            throw new SqxException("ERROR_50002");
        }

        EnergyInfoVo vo = new EnergyInfoVo();
        BeanUtils.copyProperties(carEnergy, vo);

        return Result.success(vo);
    }

    @Override
    public Result<Void> update(EnergyUpdateBo energyUpdateBo) {
        if (!checkEnergyExistById(energyUpdateBo.getEnergyId())) {
            throw new SqxException("ERROR_50002");
        }

        if (checkEnergyExistByNameExcludeSelf(energyUpdateBo.getEnergyId(), energyUpdateBo.getEnergyName())) {
            throw new SqxException("ERROR_50005");
        }

        UpdateWrapper<CarEnergy> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarEnergy::getId, energyUpdateBo.getEnergyId())
                .set(StringUtils.isNotBlank(energyUpdateBo.getEnergyName()), CarEnergy::getEnergyName, energyUpdateBo.getEnergyName());

        carEnergyService.update(new CarEnergy(), updateWrapper);

        return Result.success();
    }

    @Override
    public Result<Void> delete(EnergyInfoBo energyInfoBo) {
        if (!checkEnergyExistById(energyInfoBo.getEnergyId())) {
            throw new SqxException("ERROR_50002");
        }

        carEnergyService.removeById(energyInfoBo.getEnergyId());
        return Result.success();
    }

    /**
     * 能源名称是否存在
     * @param energyName 能源名称
     */
    private boolean checkEnergyExistByName(String energyName) {
        QueryWrapper<CarEnergy> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarEnergy::getEnergyName, energyName);

        return carEnergyService.exists(queryWrapper);
    }

    /**
     * 能源名称是否存在 （排除自己）
     * @param energyId 能源id
     * @param energyName 能源名称
     */
    private boolean checkEnergyExistByNameExcludeSelf(Long energyId, String energyName) {
        QueryWrapper<CarEnergy> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .ne(CarEnergy::getId, energyId)
                .eq(CarEnergy::getEnergyName, energyName);

        return carEnergyService.exists(queryWrapper);
    }

    /**
     * 能源信息是否存在
     * @param energyId 能源id
     */
    private boolean checkEnergyExistById(Long energyId) {
        QueryWrapper<CarEnergy> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarEnergy::getId, energyId);

        return carEnergyService.exists(queryWrapper);
    }
}
