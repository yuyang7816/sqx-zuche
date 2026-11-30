package com.sqx.app.user.driver.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.user.driver.domain.bo.*;
import com.sqx.app.user.driver.domain.vo.UserDriverInfoVo;

/**
 * 用车人信息 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2026-03-10 14:26:59
 */
public interface UserDriverInfoService {

    void saveInfo(UserDriverInfoSaveBo userDriverInfoSaveBo);

    IPage<UserDriverInfoVo> pageInfo(UserDriverInfoPageBo userDriverInfoPageBo);

    UserDriverInfoVo info(UserDriverInfoInfoBo userDriverInfoInfoBo);

    void updateInfo(UserDriverInfoUpdateBo userDriverInfoUpdateBo);

    void delete(UserDriverInfoInfoBo userDriverInfoInfoBo);

    void updateDefault(UserDriverInfoUpdateDefaultBo userDriverInfoUpdateDefaultBo);
}
