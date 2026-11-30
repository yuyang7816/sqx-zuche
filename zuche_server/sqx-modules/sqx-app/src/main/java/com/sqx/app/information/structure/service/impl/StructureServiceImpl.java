package com.sqx.app.information.structure.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.structure.db.service.ICarStructureService;
import com.sqx.app.information.structure.domain.CarStructure;
import com.sqx.app.information.structure.domain.bo.StructureInfoBo;
import com.sqx.app.information.structure.domain.bo.StructurePageBo;
import com.sqx.app.information.structure.domain.bo.StructureSaveBo;
import com.sqx.app.information.structure.domain.bo.StructureUpdateBo;
import com.sqx.app.information.structure.domain.vo.StructureInfoVo;
import com.sqx.app.information.structure.service.StructureService;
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
public class StructureServiceImpl implements StructureService {
    @Resource
    private ICarStructureService carStructureService;

    @Override
    public Result<Void> save(StructureSaveBo structureSaveBo) {
        if (checkStructureExistByName(structureSaveBo.getStructureName())) {
            throw new SqxException("ERROR_50005");
        }

        CarStructure carStructure = new CarStructure();
        BeanUtils.copyProperties(structureSaveBo, carStructure);

        if (!carStructureService.save(carStructure)) {
            throw new SqxException("ERROR_50001");
        }

        return Result.success();
    }

    @Override
    public Result<IPage<StructureInfoVo>> page(StructurePageBo structurePageBo) {
        Page<CarStructure> initPage = PageUtil.initPage(structurePageBo.getPage(), structurePageBo.getLimit());

        QueryWrapper<CarStructure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(structurePageBo.getLanguageType()), CarStructure::getLanguageType, structurePageBo.getLanguageType())
                .like(StringUtils.isNotBlank(structurePageBo.getStructureName()), CarStructure::getStructureName, structurePageBo.getStructureName())
                .orderByDesc(CarStructure::getCreateTime);

        IPage<CarStructure> carStructurePage = carStructureService.page(initPage, queryWrapper);
        List<StructureInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(carStructurePage.getRecords())) {
            for (CarStructure carStructure : carStructurePage.getRecords()) {
                StructureInfoVo vo = new StructureInfoVo();
                BeanUtils.copyProperties(carStructure, vo);

                voList.add(vo);
            }
        }

        IPage<StructureInfoVo> voIPage = PageUtil.copyPage(carStructurePage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<StructureInfoVo> info(StructureInfoBo structureInfoBo) {
        CarStructure carStructure = carStructureService.getById(structureInfoBo.getStructureId());
        if (Objects.isNull(carStructure)) {
            throw new SqxException("ERROR_50002");
        }

        StructureInfoVo vo = new StructureInfoVo();
        BeanUtils.copyProperties(structureInfoBo, vo);

        return Result.success(vo);
    }

    @Override
    public Result<Void> update(StructureUpdateBo structureUpdateBo) {
        if (checkSeatExistByNameExcludeSelf(structureUpdateBo.getStructureId(), structureUpdateBo.getStructureName())) {
            throw new SqxException("ERROR_50005");
        }

        UpdateWrapper<CarStructure> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarStructure::getId, structureUpdateBo.getStructureId())
                .set(StringUtils.isNotBlank(structureUpdateBo.getStructureName()), CarStructure::getStructureName, structureUpdateBo.getStructureName());

        if (!carStructureService.update(new CarStructure(), updateWrapper)) {
            throw new SqxException("ERROR_50003");
        }

        return Result.success();
    }

    @Override
    public Result<Void> delete(StructureInfoBo structureInfoBo) {
        if (!checkSeatExistById(structureInfoBo.getStructureId())) {
            throw new SqxException("ERROR_50002");
        }

        if (!carStructureService.removeById(structureInfoBo.getStructureId())) {
            throw new SqxException("ERROR_50004");
        }

        return Result.success();
    }

    /**
     * 查询结构是否存在
     * @param structureId 结构id
     * @return
     */
    private boolean checkSeatExistById(Long structureId) {
        QueryWrapper<CarStructure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarStructure::getId, structureId);

        return carStructureService.exists(queryWrapper);
    }

    /**
     * 校验结构名称是否存在
     * @param structureName 结构名称
     */
    private boolean checkStructureExistByName(String structureName) {
        QueryWrapper<CarStructure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarStructure::getStructureName, structureName);

        return carStructureService.exists(queryWrapper);
    }

    /**
     * 校验结构名称是否存在 （排除自己）
     * @param structureName 结构名称
     */
    private boolean checkSeatExistByNameExcludeSelf(Long structureId, String structureName) {
        QueryWrapper<CarStructure> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .ne(CarStructure::getId, structureId)
                .eq(CarStructure::getStructureName, structureName);

        return carStructureService.exists(queryWrapper);
    }
}
