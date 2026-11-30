package com.sqx.app.shop.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.domain.vo.ShopByModelGetVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Administrator
* @description 针对表【car_shop(商户信息)】的数据库操作Mapper
* @createDate 2024-09-11 10:12:27
* @Entity com.sqx.domain.repository.entity.CarShop
*/
public interface CarShopMapper extends BaseMapper<CarShop> {

    List<ShopByModelGetVo> getByModelId(@Param("modelId") Long modelId,
                                        @Param("isTake") Integer isTake,
                                        @Param("isBack") Integer isBack);

    void updateShopEvaluateStar(@Param("shopId") Long shopId);
}




