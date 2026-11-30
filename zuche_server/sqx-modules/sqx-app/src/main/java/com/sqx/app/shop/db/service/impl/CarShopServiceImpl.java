package com.sqx.app.shop.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.db.service.ICarShopService;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.domain.vo.ShopByModelGetVo;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author Administrator
* @description 针对表【car_shop(商户信息)】的数据库操作Service实现
* @createDate 2024-09-11 10:12:27
*/
@Service
public class CarShopServiceImpl extends ServiceImpl<CarShopMapper, CarShop>
    implements ICarShopService {

    @Override
    public List<ShopByModelGetVo> getByModelId(Long modelId,Integer isTake,Integer isBack) {
        return this.baseMapper.getByModelId(modelId,isTake,isBack);
    }
}




