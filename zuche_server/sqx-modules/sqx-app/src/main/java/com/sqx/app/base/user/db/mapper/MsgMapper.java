package com.sqx.app.base.user.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.base.user.domain.entity.Msg;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户
 *
 */
@Mapper
public interface MsgMapper extends BaseMapper<Msg> {

    Msg findByPhone(@Param("phone") String phone);

    Msg findByPhoneAndCode(@Param("phone") String phone,
                           @Param("msg") String msg);



}
