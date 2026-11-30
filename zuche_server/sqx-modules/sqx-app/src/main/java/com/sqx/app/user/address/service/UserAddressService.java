package com.sqx.app.user.address.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.user.address.domain.bo.*;
import com.sqx.app.user.address.domain.vo.UserAddressVo;

/**
 * 用户地址 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 10:12:21
 */
public interface UserAddressService {

    void saveInfo(UserAddressSaveBo userAddressSaveBo);

    IPage<UserAddressVo> pageInfo(UserAddressPageBo userAddressPageBo);

    UserAddressVo info(UserAddressInfoBo userAddressInfoBo);

    void updateInfo(UserAddressUpdateBo userAddressUpdateBo);

    void delete(UserAddressInfoBo userAddressInfoBo);

    void updateDefaultAddress(UserAddressUpdateDefaultBo userAddressUpdateDefaultBo);
}
