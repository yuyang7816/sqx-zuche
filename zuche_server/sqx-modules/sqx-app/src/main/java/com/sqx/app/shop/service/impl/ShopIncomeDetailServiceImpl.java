package com.sqx.app.shop.service.impl;

import com.sqx.app.shop.domain.CarShopIncomeDetail;
import com.sqx.app.shop.service.ICarShopIncomeDetailService;
import com.sqx.app.shop.service.ShopIncomeDetailService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/9/23
 */
@Service
public class ShopIncomeDetailServiceImpl implements ShopIncomeDetailService {
    @Resource
    private ICarShopIncomeDetailService carShopIncomeDetailService;

    @Override
    public void saveAllLanguage(CarShopIncomeDetail carShopIncomeDetail, String[] titleParam) {

    }
}
