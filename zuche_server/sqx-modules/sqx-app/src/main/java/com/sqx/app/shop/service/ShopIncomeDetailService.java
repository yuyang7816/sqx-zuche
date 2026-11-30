package com.sqx.app.shop.service;


import com.sqx.app.shop.domain.CarShopIncomeDetail;

/**
 * @author chengming
 * @since 2024/9/23
 */
public interface ShopIncomeDetailService {

    /**
     * 保存所有语言版本的店铺收益
     * @param carShopIncomeDetail 店铺收益
     * @param titleParam 标题参数列表
     */
    void saveAllLanguage(CarShopIncomeDetail carShopIncomeDetail, String[] titleParam);
}
