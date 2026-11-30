package com.sqx.app.information.type.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.type.db.service.ICarTypeService;
import com.sqx.app.information.type.domain.CarType;
import com.sqx.app.information.type.domain.bo.TypeInfoBo;
import com.sqx.app.information.type.domain.bo.TypePageBo;
import com.sqx.app.information.type.domain.bo.TypeSaveBo;
import com.sqx.app.information.type.domain.bo.TypeUpdateBo;
import com.sqx.app.information.type.domain.vo.TypeInfoVo;
import com.sqx.app.information.type.service.TypeService;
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
public class TypeServiceImpl implements TypeService {
    @Resource
    private ICarTypeService carTypeService;

    @Override
    public Result<Void> save(TypeSaveBo typeSaveBo) {
        if (checkTypeExistByName(typeSaveBo.getTypeName())) {
            throw new SqxException("ERROR_50005");
        }

        CarType carType = new CarType();
        BeanUtils.copyProperties(typeSaveBo, carType);
        carTypeService.save(carType);

        return Result.success();
    }

    @Override
    public Result<IPage<TypeInfoVo>> page(TypePageBo typePageBo) {
        Page<CarType> initPage = PageUtil.initPage(typePageBo.getPage(), typePageBo.getLimit());

        QueryWrapper<CarType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(typePageBo.getLanguageType()), CarType::getLanguageType, typePageBo.getLanguageType())
                .like(StringUtils.isNotBlank(typePageBo.getTypeName()),CarType::getTypeName, typePageBo.getTypeName());

        IPage<CarType> carTypeIPage = carTypeService.page(initPage, queryWrapper);
        List<TypeInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(carTypeIPage.getRecords())) {
            for (CarType carType : carTypeIPage.getRecords()) {
                TypeInfoVo vo = new TypeInfoVo();
                BeanUtils.copyProperties(carType, vo);

                voList.add(vo);
            }
        }

        IPage<TypeInfoVo> voIPage = PageUtil.copyPage(carTypeIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<TypeInfoVo> info(TypeInfoBo typeInfoBo) {
        CarType carType = carTypeService.getById(typeInfoBo.getTypeId());
        if (Objects.isNull(carType)) {
            throw new SqxException("ERROR_50002");
        }

        TypeInfoVo vo = new TypeInfoVo();
        BeanUtils.copyProperties(carType, vo);

        return Result.success(vo);
    }

    @Override
    public Result<Void> update(TypeUpdateBo typeUpdateBo) {
        if (!checkTypeExistById(typeUpdateBo.getTypeId())) {
            throw new SqxException("ERROR_50002");
        }

        if (checkTypeExistByNameExcludeSelf(typeUpdateBo.getTypeId(), typeUpdateBo.getTypeName())) {
            throw new SqxException("ERROR_50005");
        }

        UpdateWrapper<CarType> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarType::getId, typeUpdateBo.getTypeId())
                .set(StringUtils.isNotBlank(typeUpdateBo.getTypeName()), CarType::getTypeName, typeUpdateBo.getTypeName())
                .set(StringUtils.isNotBlank(typeUpdateBo.getTypeImg()), CarType::getTypeImg, typeUpdateBo.getTypeImg());

        carTypeService.update(new CarType(), updateWrapper);

        return Result.success();
    }

    @Override
    public Result<Void> delete(TypeInfoBo typeInfoBo) {
        if (!checkTypeExistById(typeInfoBo.getTypeId())) {
            throw new SqxException("ERROR_50002");
        }

        carTypeService.removeById(typeInfoBo.getTypeId());
        return Result.success();
    }

    /**
     * 查询车辆种类是否存在
     * @param typeId 种类id
     */
    private boolean checkTypeExistById(Long typeId) {
        QueryWrapper<CarType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarType::getId, typeId);

        return carTypeService.exists(queryWrapper);
    }

    /**
     * 校验车辆种类是否存在
     * @param typeName 车辆种类名称
     */
    private boolean checkTypeExistByName(String typeName) {
        QueryWrapper<CarType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarType::getTypeName, typeName);

        return carTypeService.exists(queryWrapper);
    }


    /**
     * 校验车辆种类是否存在 （排除自己）
     * @param typeId 车辆种类id
     * @param typeName 车辆种类名称
     */
    private boolean checkTypeExistByNameExcludeSelf(Long typeId, String typeName) {
        QueryWrapper<CarType> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .ne(CarType::getId,typeId)
                .eq(CarType::getTypeName, typeName);

        return carTypeService.exists(queryWrapper);
    }
}
