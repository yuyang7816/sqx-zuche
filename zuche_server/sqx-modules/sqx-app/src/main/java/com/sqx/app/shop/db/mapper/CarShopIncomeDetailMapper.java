package com.sqx.app.shop.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.app.shop.domain.CarShopIncomeDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;

/**
* @author Administrator
* @description 针对表【car_shop_income_detail(店铺收益明细)】的数据库操作Mapper
* @createDate 2024-09-20 14:05:24
* @Entity com.sqx.domain.repository.entity.CarShopIncomeDetail
*/
@Mapper
public interface CarShopIncomeDetailMapper extends BaseMapper<CarShopIncomeDetail> {

    BigDecimal getByShopId(@Param("shopId") Long shopId);

}




