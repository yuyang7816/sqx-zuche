package com.sqx.app.information.color.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.color.db.service.ICarColorService;
import com.sqx.app.information.color.domain.CarColor;
import com.sqx.app.information.color.domain.bo.ColorInfoBo;
import com.sqx.app.information.color.domain.bo.ColorPageBo;
import com.sqx.app.information.color.domain.bo.ColorSaveBo;
import com.sqx.app.information.color.domain.bo.ColorUpdateBo;
import com.sqx.app.information.color.domain.vo.ColorInfoVo;
import com.sqx.app.information.color.service.ColorService;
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
 * @since 2024/9/12
 */
@Service
public class ColorServiceImpl implements ColorService {
    @Resource
    private ICarColorService carColorService;

    @Override
    public Result<Void> save(ColorSaveBo colorSaveBo) {
        if (checkColorExistByName(colorSaveBo.getColorName())) {
            throw new SqxException("ERROR_50005");
        }

        CarColor carColor = new CarColor();
        BeanUtils.copyProperties(colorSaveBo, carColor);

        if (!carColorService.save(carColor)) {
            throw new SqxException("ERROR_50001");
        }

        return Result.success();
    }

    @Override
    public Result<ColorInfoVo> info(ColorInfoBo colorInfoBo) {
        CarColor carColor = carColorService.getById(colorInfoBo.getColorId());
        if (Objects.isNull(carColor)) {
            throw new SqxException("ERROR_50002");
        }

        ColorInfoVo vo = new ColorInfoVo();
        BeanUtils.copyProperties(carColor, vo);

        return Result.success(vo);
    }

    @Override
    public Result<IPage<ColorInfoVo>> page(ColorPageBo colorPageBo) {
        Page<CarColor> initPage = PageUtil.initPage(colorPageBo.getPage(), colorPageBo.getLimit());

        QueryWrapper<CarColor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(colorPageBo.getColorName()), CarColor::getColorName, colorPageBo.getColorName())
                .eq(StringUtils.isNotBlank(colorPageBo.getColorHex()), CarColor::getColorHex, colorPageBo.getColorHex())
                .eq(StringUtils.isNotBlank(colorPageBo.getLanguageType()), CarColor::getLanguageType, colorPageBo.getLanguageType())
                .orderByDesc(CarColor::getCreateTime);

        IPage<CarColor> colorIPage = carColorService.page(initPage, queryWrapper);

        List<ColorInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(colorIPage.getRecords())) {
            for (CarColor carColor : colorIPage.getRecords()) {
                ColorInfoVo vo = new ColorInfoVo();
                BeanUtils.copyProperties(carColor, vo);

                voList.add(vo);
            }
        }

        IPage<ColorInfoVo> voIPage = PageUtil.copyPage(colorIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<Void> update(ColorUpdateBo colorUpdateBo) {
        if (checkColorExistByNameExcludeSelf(colorUpdateBo.getColorId(), colorUpdateBo.getColorName())) {
            throw new SqxException("ERROR_50005");
        }

        UpdateWrapper<CarColor> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarColor::getId, colorUpdateBo.getColorId())
                .set(StringUtils.isNotBlank(colorUpdateBo.getColorName()), CarColor::getColorName, colorUpdateBo.getColorName())
                .set(StringUtils.isNotBlank(colorUpdateBo.getColorHex()), CarColor::getColorHex, colorUpdateBo.getColorHex())
                .set(StringUtils.isNotBlank(colorUpdateBo.getColorImg()), CarColor::getColorImg, colorUpdateBo.getColorImg());

        if (!carColorService.update(new CarColor(), updateWrapper)) {
            throw new SqxException("ERROR_50003");
        }

        return Result.success();
    }

    @Override
    public Result<Void> delete(ColorInfoBo colorInfoBo) {
        if (!checkColorExistById(colorInfoBo.getColorId())) {
            throw new SqxException("ERROR_50002");
        }

        if (!carColorService.removeById(colorInfoBo.getColorId())) {
            throw new SqxException("ERROR_50004");
        }

        return Result.success();
    }

    /**
     * 查询颜色信息是否存在
     * @param colorId 颜色id
     * @return
     */
    private boolean checkColorExistById(Long colorId) {
        QueryWrapper<CarColor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarColor::getId, colorId);

        return carColorService.exists(queryWrapper);
    }

    /**
     * 查询颜色名称是否已存在 排除自己
     * @param colorId 颜色id
     * @param colorName 颜色名称
     * @return
     */
    private boolean checkColorExistByNameExcludeSelf(Long colorId, String colorName) {
        QueryWrapper<CarColor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .ne(CarColor::getId,colorId)
                .eq(CarColor::getColorName, colorName);

        return carColorService.exists(queryWrapper);
    }

    /**
     * 查询颜色名称是否已存在
     * @param colorName 颜色名称
     * @return
     */
    private boolean checkColorExistByName(String colorName) {
        QueryWrapper<CarColor> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarColor::getColorName, colorName);

        return carColorService.exists(queryWrapper);
    }
}
