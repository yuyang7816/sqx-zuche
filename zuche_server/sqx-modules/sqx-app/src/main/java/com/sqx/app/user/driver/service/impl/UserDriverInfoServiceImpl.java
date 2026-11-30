package com.sqx.app.user.driver.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.user.driver.db.service.IUserDriverInfoService;
import com.sqx.app.user.driver.domain.bo.*;
import com.sqx.app.user.driver.domain.entity.UserDriverInfo;
import com.sqx.app.user.driver.domain.vo.UserDriverInfoVo;
import com.sqx.app.user.driver.service.UserDriverInfoService;
import com.sqx.common.core.exception.BizException;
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
 * 用车人信息 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 14:26:59
 */
@Service
public class UserDriverInfoServiceImpl implements UserDriverInfoService {

    @Resource
    private IUserDriverInfoService iUserDriverInfoService;

    @Override
    public void saveInfo(UserDriverInfoSaveBo userDriverInfoSaveBo) {
        UserDriverInfo userDriverInfo1 = iUserDriverInfoService.getOne(new LambdaQueryWrapper<UserDriverInfo>()
                .eq(UserDriverInfo::getIdCard,userDriverInfoSaveBo.getIdCard()));
        if (Objects.nonNull(userDriverInfo1)) {
            throw new BizException("该身份证号已被使用，无法添加！");
        }
        UserDriverInfo userDriverInfo2 = iUserDriverInfoService.getOne(new LambdaQueryWrapper<UserDriverInfo>()
                .eq(UserDriverInfo::getPhone,userDriverInfoSaveBo.getPhone()));
        if (Objects.nonNull(userDriverInfo2)) {
            throw new BizException("该手机号已被使用，无法添加！");
        }
        if (1 == userDriverInfoSaveBo.getIsDefault() && checkDefaultAddressExists(userDriverInfoSaveBo.getUserId())) {
            iUserDriverInfoService.update(new UserDriverInfo(), new LambdaUpdateWrapper<UserDriverInfo>()
                    .eq(UserDriverInfo::getUserId, userDriverInfoSaveBo.getUserId())
                    .eq(UserDriverInfo::getIsDefault, 1)
                    .set(UserDriverInfo::getIsDefault, 0)
            );
        }

        UserDriverInfo userDriverInfo = new UserDriverInfo();
        BeanUtils.copyProperties(userDriverInfoSaveBo, userDriverInfo);

        iUserDriverInfoService.save(userDriverInfo);
    }

    private boolean checkDefaultAddressExists(Long userId) {
        return iUserDriverInfoService.exists(new LambdaQueryWrapper<UserDriverInfo>()
                .eq(UserDriverInfo::getUserId, userId)
                .eq(UserDriverInfo::getIsDefault, 1)
        );
    }

    @Override
    public IPage<UserDriverInfoVo> pageInfo(UserDriverInfoPageBo userDriverInfoPageBo) {
        Page<UserDriverInfo> initPage = PageUtil.initPage(userDriverInfoPageBo.getPage(), userDriverInfoPageBo.getLimit());

        QueryWrapper<UserDriverInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(userDriverInfoPageBo.getUserId()), UserDriverInfo::getUserId, userDriverInfoPageBo.getUserId())
                .eq(Objects.nonNull(userDriverInfoPageBo.getIsDefault()), UserDriverInfo::getIsDefault, userDriverInfoPageBo.getIsDefault())
                .like(StringUtils.isNotBlank(userDriverInfoPageBo.getName()), UserDriverInfo::getName, userDriverInfoPageBo.getName())
                .like(StringUtils.isNotBlank(userDriverInfoPageBo.getPhone()), UserDriverInfo::getPhone, userDriverInfoPageBo.getPhone())
                .like(StringUtils.isNotBlank(userDriverInfoPageBo.getIdCard()), UserDriverInfo::getIdCard, userDriverInfoPageBo.getIdCard())
                .orderByDesc(UserDriverInfo::getCreateTime);

        IPage<UserDriverInfo> iPage = iUserDriverInfoService.page(initPage, queryWrapper);
        List<UserDriverInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (UserDriverInfo record : iPage.getRecords()) {
                UserDriverInfoVo vo = new UserDriverInfoVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<UserDriverInfoVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public UserDriverInfoVo info(UserDriverInfoInfoBo userDriverInfoInfoBo) {
        UserDriverInfo userDriverInfo = iUserDriverInfoService.getById(userDriverInfoInfoBo.getId());
        if (Objects.isNull(userDriverInfo)) {
            throw new BizException("信息不存在");
        }

        UserDriverInfoVo vo = new UserDriverInfoVo();
        BeanUtils.copyProperties(userDriverInfo, vo);
        return vo;
    }

    @Override
    public void updateInfo(UserDriverInfoUpdateBo userDriverInfoUpdateBo) {
        UserDriverInfo userDriverInfo1 = iUserDriverInfoService.getOne(new LambdaQueryWrapper<UserDriverInfo>()
                .eq(UserDriverInfo::getIdCard,userDriverInfoUpdateBo.getIdCard()));
        if (Objects.nonNull(userDriverInfo1) && !Objects.equals(userDriverInfo1.getId(), userDriverInfoUpdateBo.getId())) {
            throw new BizException("该身份证号已被使用，无法修改！");
        }
        UserDriverInfo userDriverInfo2 = iUserDriverInfoService.getOne(new LambdaQueryWrapper<UserDriverInfo>()
                .eq(UserDriverInfo::getPhone,userDriverInfoUpdateBo.getPhone()));
        if (Objects.nonNull(userDriverInfo2) && !Objects.equals(userDriverInfo2.getId(), userDriverInfoUpdateBo.getId())) {
            throw new BizException("该手机号已被使用，无法修改！");
        }
        UserDriverInfo userDriverInfo = new UserDriverInfo();
        BeanUtils.copyProperties(userDriverInfoUpdateBo, userDriverInfo);

        iUserDriverInfoService.updateById(userDriverInfo);
    }

    @Override
    public void delete(UserDriverInfoInfoBo userDriverInfoInfoBo) {
        iUserDriverInfoService.removeById(userDriverInfoInfoBo.getId());
    }

    @Override
    public void updateDefault(UserDriverInfoUpdateDefaultBo userDriverInfoUpdateDefaultBo) {
        iUserDriverInfoService.update(new LambdaUpdateWrapper<UserDriverInfo>()
                .eq(UserDriverInfo::getUserId, userDriverInfoUpdateDefaultBo.getUserId())
                .eq(UserDriverInfo::getIsDefault, 1)
                .set(UserDriverInfo::getIsDefault, 0)
        );

        iUserDriverInfoService.update(new LambdaUpdateWrapper<UserDriverInfo>()
                .eq(UserDriverInfo::getId, userDriverInfoUpdateDefaultBo.getId())
                .set(UserDriverInfo::getIsDefault, 1)
        );
    }
}
