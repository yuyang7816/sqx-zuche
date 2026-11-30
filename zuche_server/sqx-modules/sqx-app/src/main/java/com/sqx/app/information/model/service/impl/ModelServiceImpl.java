package com.sqx.app.information.model.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.model.db.service.ICarModelService;
import com.sqx.app.information.model.domain.CarModel;
import com.sqx.app.information.model.domain.bo.ModelInfoBo;
import com.sqx.app.information.model.domain.bo.ModelPageBo;
import com.sqx.app.information.model.domain.bo.ModelSaveBo;
import com.sqx.app.information.model.domain.bo.ModelUpdateBo;
import com.sqx.app.information.model.domain.vo.ModelInfoVo;
import com.sqx.app.information.model.service.ModelService;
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
 * @since 2024/9/11
 */
@Service
public class ModelServiceImpl implements ModelService {
    @Resource
    private ICarModelService carModelService;

    @Override
    public Result<Void> save(ModelSaveBo modelSaveBo) {
        if (checkCarModelExistByName(modelSaveBo.getModelName())) {
            throw new SqxException("ERROR_50005");
        }

        CarModel carModel = new CarModel();
        BeanUtils.copyProperties(modelSaveBo, carModel);

        if (!carModelService.save(carModel)) {
            throw new SqxException("ERROR_50001");
        }

        return Result.success();
    }

    @Override
    public Result<IPage<ModelInfoVo>> page(ModelPageBo modelPageBo) {
        Page<CarModel> initPage = PageUtil.initPage(modelPageBo.getPage(), modelPageBo.getLimit());

        QueryWrapper<CarModel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(modelPageBo.getModelName()), CarModel::getModelName, modelPageBo.getModelName())
                .eq(modelPageBo.getBrandId() != null, CarModel::getBrandId, modelPageBo.getBrandId());

        IPage<CarModel> carModelIPage = carModelService.page(initPage, queryWrapper);
        List<ModelInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(carModelIPage.getRecords())) {
            for (CarModel carModel : carModelIPage.getRecords()) {
                ModelInfoVo vo = new ModelInfoVo();
                BeanUtils.copyProperties(carModel, vo);

                voList.add(vo);
            }
        }

        IPage<ModelInfoVo> voIPage = PageUtil.copyPage(carModelIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<ModelInfoVo> info(ModelInfoBo modelInfoBo) {
        CarModel carModel = carModelService.getById(modelInfoBo.getModelId());
        if (Objects.isNull(carModel)) {
            throw new SqxException("ERROR_50002");
        }

        ModelInfoVo vo = new ModelInfoVo();
        BeanUtils.copyProperties(carModel, vo);

        return Result.success(vo);
    }

    @Override
    public Result<Void> update(ModelUpdateBo modelUpdateBo) {
        if (!checkCarModelExistById(modelUpdateBo.getModelId())) {
            throw new SqxException("ERROR_50002");
        }

        UpdateWrapper<CarModel> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarModel::getId, modelUpdateBo.getModelId())
                .set(StringUtils.isNotBlank(modelUpdateBo.getModelName()), CarModel::getModelName, modelUpdateBo.getModelName())
                .set(StringUtils.isNotBlank(modelUpdateBo.getModelImg()), CarModel::getModelImg, modelUpdateBo.getModelImg());

        if (!carModelService.update(new CarModel(), updateWrapper)) {
            throw new SqxException("ERROR_50003");
        }

        return Result.success();
    }

    @Override
    public Result<Void> delete(ModelInfoBo modelInfoBo) {
        if (!checkCarModelExistById(modelInfoBo.getModelId())) {
            throw new SqxException("ERROR_50002");
        }

        if (!carModelService.removeById(modelInfoBo.getModelId())) {
            throw new SqxException("ERROR_50004");
        }

        return Result.success();
    }

    /**
     * 查询车辆型号名称是否存在
     *
     * @param modelId
     * @return
     */
    private boolean checkCarModelExistById(Long modelId) {
        QueryWrapper<CarModel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarModel::getId, modelId);

        return carModelService.exists(queryWrapper);
    }

    /**
     * 查询车辆型号名称是否存在
     *
     * @param modelName
     * @return
     */
    private boolean checkCarModelExistByName(String modelName) {
        QueryWrapper<CarModel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(CarModel::getModelName, modelName);

        return carModelService.exists(queryWrapper);
    }
}
