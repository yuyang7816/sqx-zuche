package com.sqx.app.carUsagePolicy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.carUsagePolicy.db.service.ICarUsagePolicyService;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyInfoBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyPageBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicySaveBo;
import com.sqx.app.carUsagePolicy.domain.bo.CarUsagePolicyUpdateBo;
import com.sqx.app.carUsagePolicy.domain.entity.CarUsagePolicy;
import com.sqx.app.carUsagePolicy.domain.vo.CarUsagePolicyVo;
import com.sqx.app.carUsagePolicy.service.CarUsagePolicyService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 用车规则 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-02-25 10:37:00
 */
@Service
public class CarUsagePolicyServiceImpl implements CarUsagePolicyService {

    @Resource
    private ICarUsagePolicyService iCarUsagePolicyService;

    @Override
    public void saveInfo(CarUsagePolicySaveBo carUsagePolicySaveBo) {
        CarUsagePolicy carUsagePolicy = new CarUsagePolicy();
        BeanUtils.copyProperties(carUsagePolicySaveBo, carUsagePolicy);

        iCarUsagePolicyService.save(carUsagePolicy);
    }

    @Override
    public IPage<CarUsagePolicyVo> pageInfo(CarUsagePolicyPageBo carUsagePolicyPageBo) {
        Page<CarUsagePolicy> initPage = PageUtil.initPage(carUsagePolicyPageBo.getPage(), carUsagePolicyPageBo.getLimit());

        QueryWrapper<CarUsagePolicy> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .orderByDesc(CarUsagePolicy::getCreateTime);

        IPage<CarUsagePolicy> iPage = iCarUsagePolicyService.page(initPage, queryWrapper);
        List<CarUsagePolicyVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (CarUsagePolicy record : iPage.getRecords()) {
                CarUsagePolicyVo vo = new CarUsagePolicyVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<CarUsagePolicyVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public CarUsagePolicyVo info(CarUsagePolicyInfoBo carUsagePolicyInfoBo) {
        CarUsagePolicy carUsagePolicy = iCarUsagePolicyService.getById(carUsagePolicyInfoBo.getId());
        if (Objects.isNull(carUsagePolicy)) {
            throw new BizException("信息不存在");
        }

        CarUsagePolicyVo vo = new CarUsagePolicyVo();
        BeanUtils.copyProperties(carUsagePolicy, vo);
        return vo;
    }

    @Override
    public void updateInfo(CarUsagePolicyUpdateBo carUsagePolicyUpdateBo) {
        CarUsagePolicy carUsagePolicy = new CarUsagePolicy();
        BeanUtils.copyProperties(carUsagePolicyUpdateBo, carUsagePolicy);

        iCarUsagePolicyService.updateById(carUsagePolicy);
    }

    @Override
    public void delete(CarUsagePolicyInfoBo carUsagePolicyInfoBo) {
        iCarUsagePolicyService.removeById(carUsagePolicyInfoBo.getId());
    }

    @Override
    public List<CarUsagePolicyVo> list() {
        List<CarUsagePolicy> list = iCarUsagePolicyService.list();
        List<CarUsagePolicyVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(list)) {
            for (CarUsagePolicy record : list) {
                CarUsagePolicyVo vo = new CarUsagePolicyVo();
                BeanUtils.copyProperties(record, vo);
                voList.add(vo);
            }
        }

        return voList;
    }
}
