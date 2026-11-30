package com.sqx.app.base.user.db.service;

import com.sqx.app.base.user.domain.entity.UserMoneyDetails;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigDecimal;

/**
* @author Admin
* @description 针对表【user_money_details(用户钱包明细)】的数据库操作Service
* @createDate 2026-04-28 10:31:10
*/
public interface UserMoneyDetailsService extends IService<UserMoneyDetails> {

    BigDecimal getOneProfit(Long userId, Integer level);

}
