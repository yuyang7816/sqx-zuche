package com.sqx.app.information.brand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.information.brand.db.service.ICarBrandService;
import com.sqx.app.information.brand.domain.CarBrand;
import com.sqx.app.information.brand.domain.bo.BrandInfoBo;
import com.sqx.app.information.brand.domain.bo.BrandPageBo;
import com.sqx.app.information.brand.domain.bo.BrandSaveBo;
import com.sqx.app.information.brand.domain.bo.BrandUpdateBo;
import com.sqx.app.information.brand.domain.vo.BrandInfoVo;
import com.sqx.app.information.brand.service.BrandService;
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
public class BrandServiceImpl implements BrandService {
    @Resource
    private ICarBrandService carBrandService;

    @Override
    public Result<Void> save(BrandSaveBo brandSaveBo) {
        if (checkBrandExistByName(brandSaveBo.getBrandName())) {
            throw new SqxException("ERROR_50005");
        }

        CarBrand carBrand = new CarBrand();
        BeanUtils.copyProperties(brandSaveBo, carBrand);

        if (!carBrandService.save(carBrand)) {
            throw new SqxException("ERROR_50001");
        }

        return Result.success();
    }

    @Override
    public Result<IPage<BrandInfoVo>> page(BrandPageBo brandPageBo) {
        Page<CarBrand> initPage = PageUtil.initPage(brandPageBo.getPage(), brandPageBo.getLimit());

        QueryWrapper<CarBrand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(brandPageBo.getBrandName()), CarBrand::getBrandName, brandPageBo.getBrandName())
                .eq(StringUtils.isNotBlank(brandPageBo.getLanguageType()), CarBrand::getLanguageType, brandPageBo.getLanguageType());

        IPage<CarBrand> carBrandIPage = carBrandService.page(initPage, queryWrapper);

        List<BrandInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(carBrandIPage.getRecords())) {
            for (CarBrand carBrand : carBrandIPage.getRecords()) {
                BrandInfoVo vo = new BrandInfoVo();
                BeanUtils.copyProperties(carBrand, vo);

                voList.add(vo);
            }
        }

        IPage<BrandInfoVo> voIPage = PageUtil.copyPage(carBrandIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<BrandInfoVo> info(BrandInfoBo brandInfoBo) {
        CarBrand carBrand = carBrandService.getById(brandInfoBo.getBrandId());
        if (Objects.isNull(carBrand)) {
            throw new SqxException("ERROR_50002");
        }

        BrandInfoVo vo = new BrandInfoVo();
        BeanUtils.copyProperties(carBrand, vo);

        return Result.success(vo);
    }

    @Override
    public Result<Void> update(BrandUpdateBo brandUpdateBo) {
        if (checkBrandExistById(brandUpdateBo.getBrandId())) {
            throw new SqxException("ERROR_50002");
        }

        UpdateWrapper<CarBrand> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(CarBrand::getId, brandUpdateBo.getBrandId())
                .set(StringUtils.isNotBlank(brandUpdateBo.getBrandName()), CarBrand::getBrandName, brandUpdateBo.getBrandName())
                .set(StringUtils.isNotBlank(brandUpdateBo.getBrandImg()), CarBrand::getBrandImg, brandUpdateBo.getBrandImg());
        if (!carBrandService.update(new CarBrand(), updateWrapper)) {
            throw new SqxException("ERROR_50003");
        }

        return Result.success();
    }

    @Override
    public Result<Void> delete(BrandInfoBo brandInfoBo) {
        if (checkBrandExistById(brandInfoBo.getBrandId())) {
            throw new SqxException("ERROR_50002");
        }

        if (!carBrandService.removeById(brandInfoBo.getBrandId())) {
            throw new SqxException("ERROR_50004");
        }

        return Result.success();
    }

    /**
     * 根据名称查寻车辆品牌是否存在
     * @param brandId 品牌Id
     * @return
     */
    private boolean checkBrandExistById(Long brandId) {
        QueryWrapper<CarBrand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarBrand::getId, brandId);

        return carBrandService.exists(queryWrapper);
    }

    /**
     * 根据名称查寻车辆品牌是否存在
     * @param brandName 品牌名称
     * @return
     */
    private boolean checkBrandExistByName(String brandName) {
        QueryWrapper<CarBrand> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CarBrand::getBrandName, brandName);

        return carBrandService.exists(queryWrapper);
    }
}
