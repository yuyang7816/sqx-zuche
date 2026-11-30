package com.sqx.app.user.address.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.user.address.domain.bo.*;
import com.sqx.app.user.address.domain.vo.UserAddressVo;
import com.sqx.app.user.address.db.service.IUserAddressService;
import com.sqx.app.user.address.domain.entity.UserAddress;
import com.sqx.app.user.address.service.UserAddressService;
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
 * 用户地址 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 10:12:21
 */
@Service
public class UserAddressServiceImpl implements UserAddressService {

    @Resource
    private IUserAddressService iUserAddressService;

    @Override
    public void saveInfo(UserAddressSaveBo userAddressSaveBo) {
        if (1 == userAddressSaveBo.getIsDefault() && checkDefaultAddressExists(userAddressSaveBo.getUserId())) {
            iUserAddressService.update(new UserAddress(), new LambdaUpdateWrapper<UserAddress>()
                    .eq(UserAddress::getUserId, userAddressSaveBo.getUserId())
                    .eq(UserAddress::getIsDefault, 1)
                    .set(UserAddress::getIsDefault, 0)
            );
        }

        UserAddress userAddress = new UserAddress();
        BeanUtils.copyProperties(userAddressSaveBo, userAddress);

        iUserAddressService.save(userAddress);
    }

    private boolean checkDefaultAddressExists(Long userId) {
        return iUserAddressService.exists(new LambdaQueryWrapper<UserAddress>()
                .eq(UserAddress::getUserId, userId)
                .eq(UserAddress::getIsDefault, 1)
        );
    }

    @Override
    public IPage<UserAddressVo> pageInfo(UserAddressPageBo userAddressPageBo) {
        Page<UserAddress> initPage = PageUtil.initPage(userAddressPageBo.getPage(), userAddressPageBo.getLimit());

        QueryWrapper<UserAddress> queryWrapper = new QueryWrapper<>();
        String city = userAddressPageBo.getCity();
        queryWrapper.lambda()
                .eq(Objects.nonNull(userAddressPageBo.getUserId()), UserAddress::getUserId, userAddressPageBo.getUserId())
                .like(StringUtils.isNotBlank(userAddressPageBo.getReceiverName()), UserAddress::getReceiverName, userAddressPageBo.getReceiverName())
                .like(StringUtils.isNotBlank(userAddressPageBo.getReceiverPhone()), UserAddress::getReceiverPhone, userAddressPageBo.getReceiverPhone())
                .like(StringUtils.isNotBlank(userAddressPageBo.getProvinceCode()), UserAddress::getProvinceCode, userAddressPageBo.getProvinceCode())
                .like(StringUtils.isNotBlank(userAddressPageBo.getProvince()), UserAddress::getProvince, userAddressPageBo.getProvince())
                .like(StringUtils.isNotBlank(userAddressPageBo.getCityCode()), UserAddress::getCityCode, userAddressPageBo.getCityCode())
                .like(StringUtils.isNotBlank(userAddressPageBo.getDistrictCode()), UserAddress::getDistrictCode, userAddressPageBo.getDistrictCode())
                .like(StringUtils.isNotBlank(userAddressPageBo.getDistrict()), UserAddress::getDistrict, userAddressPageBo.getDistrict())
                .like(StringUtils.isNotBlank(userAddressPageBo.getPostalCode()), UserAddress::getPostalCode, userAddressPageBo.getPostalCode())
                .and(StringUtils.isNotBlank(city), wrapper -> wrapper
                        .like(UserAddress::getProvince, city)
                        .or()
                        .like(UserAddress::getCity, city)
                        .or()
                        .like(UserAddress::getDistrict, city)
                        .or()
                        .like(UserAddress::getDetailAddress, city))
                .eq(Objects.nonNull(userAddressPageBo.getIsDefault()), UserAddress::getIsDefault, userAddressPageBo.getIsDefault())
                .orderByDesc(UserAddress::getCreateTime);

        IPage<UserAddress> iPage = iUserAddressService.page(initPage, queryWrapper);
        List<UserAddressVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
            for (UserAddress record : iPage.getRecords()) {
                UserAddressVo vo = new UserAddressVo();
                BeanUtils.copyProperties(record, vo);

                voList.add(vo);
            }
        }

        IPage<UserAddressVo> voIPage = PageUtil.copyPage(iPage, voList);
        return voIPage;
    }

    @Override
    public UserAddressVo info(UserAddressInfoBo userAddressInfoBo) {
        UserAddress userAddress = iUserAddressService.getById(userAddressInfoBo.getId());
        if (Objects.isNull(userAddress)) {
            throw new BizException("信息不存在");
        }

        UserAddressVo vo = new UserAddressVo();
        BeanUtils.copyProperties(userAddress, vo);
        return vo;
    }

    @Override
    public void updateInfo(UserAddressUpdateBo userAddressUpdateBo) {
        UserAddress userAddress = new UserAddress();
        BeanUtils.copyProperties(userAddressUpdateBo, userAddress);

        iUserAddressService.updateById(userAddress);
    }

    @Override
    public void delete(UserAddressInfoBo userAddressInfoBo) {
        iUserAddressService.removeById(userAddressInfoBo.getId());
    }

    @Override
    public void updateDefaultAddress(UserAddressUpdateDefaultBo userAddressUpdateDefaultBo) {
        iUserAddressService.update(new LambdaUpdateWrapper<UserAddress>()
                .eq(UserAddress::getUserId, userAddressUpdateDefaultBo.getUserId())
                .eq(UserAddress::getIsDefault, 1)
                .set(UserAddress::getIsDefault, 0)
        );

        iUserAddressService.update(new LambdaUpdateWrapper<UserAddress>()
                .eq(UserAddress::getId, userAddressUpdateDefaultBo.getId())
                .set(UserAddress::getIsDefault, 1)
        );
    }
}
