package com.sqx.app.base.user.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.user.domain.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;

/**
 * 用户
 */
@Mapper
public interface UserMapper extends BaseMapper<UserEntity> {
    IPage<HashMap<String, Object>> getUserIncomeList(@Param("pages") Page<HashMap<String, Object>> pages,
                                                     @Param("type") Integer type,
                                                     @Param("invitationCode") String invitationCode,
                                                     @Param("userId") Long userId);

    IPage<UserEntity> getAuthExtensionList(@Param("pages") Page<UserEntity> pages,
                                           @Param("invitationCode") String invitationCode);
}
