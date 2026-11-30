package com.sqx.app.information.lightType.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.lightType.db.service.ICarLightTypeService;
import com.sqx.app.information.lightType.domain.CarLightType;
import com.sqx.app.information.lightType.domain.bo.LightTypeInfoBo;
import com.sqx.app.information.lightType.domain.bo.LightTypePageBo;
import com.sqx.app.information.lightType.domain.bo.LightTypeSaveBo;
import com.sqx.app.information.lightType.domain.bo.LightTypeUpdateBo;
import com.sqx.app.information.lightType.domain.vo.LightTypeInfoVo;
import com.sqx.app.information.lightType.service.LightTypeService;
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
public class LightTypeServiceImpl implements LightTypeService {
    @Resource
    private ICarLightTypeService carLightTypeService;

    @Override
    public Result<Void> save(LightTypeSaveBo lightTypeSaveBo) {
        if (checkLightTypeExistByName(lightTypeSaveBo.getLightTypeName())) {
            throw new SqxException("ERROR_50005");
        }

        CarLightType carLightType = new CarLightType();
        BeanUtils.copyProperties(lightTypeSaveBo, carLightType);
        carLightTypeService.save(carLightType);
        return Result.success();
    }

    @Override
    public Result<IPage<LightTypeInfoVo>> page(LightTypePageBo lightTypePageBo) {
        Page<CarLightType> initPage = PageUtil.initPage(lightTypePageBo.getPage(), lightTypePageBo.getLimit());

        QueryWrapper<CarLightType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(lightTypePageBo.getLightTypeName()), CarLightType::getLightTypeName, lightTypePageBo)
                .eq(StringUtils.isNotBlank(lightTypePageBo.getLanguageType()), CarLightType::getLanguageType, lightTypePageBo.getLanguageType())
                .orderByDesc(CarLightType::getCreateTime);

        IPage<CarLightType> lightTypeIPage = carLightTypeService.page(initPage, queryWrapper);
        List<LightTypeInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(lightTypeIPage.getRecords())) {
            for (CarLightType carLightType : lightTypeIPage.getRecords()) {
                LightTypeInfoVo vo = new LightTypeInfoVo();
                BeanUtils.copyProperties(carLightType, vo);

                voList.add(vo);
            }
        }

        IPage<LightTypeInfoVo> voIPage = PageUtil.copyPage(lightTypeIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<LightTypeInfoVo> info(LightTypeInfoBo lightTypeInfoBo) {
        CarLightType carLightType = carLightTypeService.getById(lightTypeInfoBo.getLightTypeId());
        if (Objects.isNull(carLightType)) {
            throw new SqxException("ERROR_50002");
        }

        LightTypeInfoVo vo = new LightTypeInfoVo();
        BeanUtils.copyProperties(carLightType, vo);

        return Result.success(vo);
    }

    @Override
    public Result<Void> update(LightTypeUpdateBo lightTypeUpdateBo) {
        if (!checkLightTypeExistById(lightTypeUpdateBo.getLightTypeId())) {
            throw new SqxException("ERROR_50002");
        }

        if (checkLightTypeExistByNameExcludeSelf(lightTypeUpdateBo.getLightTypeId(), lightTypeUpdateBo.getLightTypeName())) {
            throw new SqxException("ERROR_50005");
        }

        UpdateWrapper<CarLightType> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarLightType::getId, lightTypeUpdateBo.getLightTypeId())
                .set(StringUtils.isNotBlank(lightTypeUpdateBo.getLightTypeName()), CarLightType::getLightTypeName, lightTypeUpdateBo.getLightTypeName())
                .set(StringUtils.isNotBlank(lightTypeUpdateBo.getImg()), CarLightType::getImg, lightTypeUpdateBo.getImg());

        carLightTypeService.update(new CarLightType(), updateWrapper);

        return Result.success();
    }

    @Override
    public Result<Void> delete(LightTypeInfoBo lightTypeInfoBo) {
        if (!checkLightTypeExistById(lightTypeInfoBo.getLightTypeId())) {
            throw new SqxException("ERROR_50002");
        }

        carLightTypeService.removeById(lightTypeInfoBo.getLightTypeId());
        return Result.success();
    }

    /**
     * 灯光类型名称是否存在
     * @param lightTypeName 灯光类型名称
     * @return
     */
    private boolean checkLightTypeExistByName(String lightTypeName) {
        QueryWrapper<CarLightType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarLightType::getLightTypeName, lightTypeName);

        return carLightTypeService.exists(queryWrapper);
    }

    /**
     * 灯光类型名称是否存在 (排除自己)
     * @param lightTypeId 灯光类型名称id
     * @param lightTypeName 灯光类型名称
     * @return
     */
    private boolean checkLightTypeExistByNameExcludeSelf(Long lightTypeId, String lightTypeName) {
        QueryWrapper<CarLightType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .ne(CarLightType::getId, lightTypeId)
                .eq(CarLightType::getLightTypeName, lightTypeName);

        return carLightTypeService.exists(queryWrapper);
    }

    /**
     * 灯光类型名称是否存在 (排除自己)
     * @param lightTypeId 灯光类型名称id
     * @return
     */
    private boolean checkLightTypeExistById(Long lightTypeId) {
        QueryWrapper<CarLightType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarLightType::getId, lightTypeId);

        return carLightTypeService.exists(queryWrapper);
    }
}
