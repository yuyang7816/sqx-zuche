package com.sqx.app.base.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.user.domain.bo.*;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.domain.vo.UserVo;
import com.sqx.common.core.domain.Result;

import java.util.HashMap;
import java.util.List;

/**
 * @author chengming
 * @since 2025/4/24
 */
public interface UserService {
    Result<UserVo> info(Long userId);

    Result<Void> forgetPassword(ForgetPasswordBO forgetPasswordBO);

    Page<UserEntity> list(ListUserBO listUserBO);

    void update(UpdateUserBO updateUserBO);

    void delete(DeleteUserBO deleteUserBO);

    void pushToSingle(String title, String content, String clientId);

    /**
     * 发送验证码
     *
     * @param phone 手机号
     * @param state 验证码类型
     * @return
     */
    Result sendMsg(String phone, String state);

    Result homePageCount(Long userId);

    Result balanceOpenMember(Long userId,Long vipId);

    Result becomeMember(MemberUserBO memberUserBO);

    HashMap<String ,Object> getExtensionData(Long userId);

    IPage<UserEntity> getExtensionList(Long userId, Integer type, Integer page, Integer limit);

    IPage<HashMap<String, Object>> getUserIncomeList(Long userId, Integer type, Integer page, Integer limit);

    IPage<UserEntity> getAuthExtensionList(Long userId, Integer page, Integer limit);

    IPage<HashMap<String, Object>> getProfitList(Long userId,Integer type, Integer page, Integer limit);

}
