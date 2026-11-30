package com.sqx.app.base.user.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.base.user.domain.entity.UserMoneyDetails;
import com.sqx.app.base.user.db.service.UserMoneyDetailsService;
import com.sqx.app.base.user.db.mapper.UserMoneyDetailsMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
* @author Admin
* @description 针对表【user_money_details(用户钱包明细)】的数据库操作Service实现
* @createDate 2026-04-28 10:31:10
*/
@Service
public class UserMoneyDetailsServiceImpl extends ServiceImpl<UserMoneyDetailsMapper, UserMoneyDetails>
    implements UserMoneyDetailsService{

    @Override
    public BigDecimal getOneProfit(Long userId, Integer level) {
        return baseMapper.getOneProfit(userId, level);
    }
}




