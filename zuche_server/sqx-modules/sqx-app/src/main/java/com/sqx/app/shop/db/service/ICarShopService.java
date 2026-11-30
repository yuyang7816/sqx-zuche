package com.sqx.app.shop.db.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.domain.vo.ShopByModelGetVo;

import java.util.List;

/**
* @author Administrator
* @description 针对表【car_shop(商户信息)】的数据库操作Service
* @createDate 2024-09-11 10:12:27
*/
public interface ICarShopService extends IService<CarShop> {

    List<ShopByModelGetVo> getByModelId(Long modelId,Integer isTake,Integer isBack);
}
