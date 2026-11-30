package com.sqx.app.base.user.db.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.user.domain.entity.UserMoneyDetails;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.HashMap;

/**
* @author Admin
* @description 针对表【user_money_details(用户钱包明细)】的数据库操作Mapper
* @createDate 2026-04-28 10:31:10
* @Entity com.sqx.app.base.user.domain.entity.UserMoneyDetails
*/
@Mapper
public interface UserMoneyDetailsMapper extends BaseMapper<UserMoneyDetails> {

    BigDecimal getOneProfit(@Param("userId") Long userId,
                            @Param("level") Integer level);

    IPage<HashMap<String, Object>> getProfitList(@Param("pages") Page<HashMap<String, Object>> pages,
                                                 @Param("userId") Long userId,
                                                 @Param("type") Integer type);
}




