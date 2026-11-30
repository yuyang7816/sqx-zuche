package com.sqx.app.shop.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.shop.domain.CarShopIncomeDetail;
import com.sqx.app.shop.domain.bo.*;
import com.sqx.app.shop.domain.vo.CarShopInfoVo;
import com.sqx.app.shop.domain.vo.IndexDataVo;
import com.sqx.app.shop.domain.vo.ShopByModelGetVo;
import com.sqx.app.shop.domain.vo.ShopRevenueVo;
import com.sqx.common.core.domain.Result;

import java.util.List;

/**
 * @author chengming
 * @since 2024/9/11
 */

public interface ShopService {
    Result<Void> save(ShopSaveBo shopSaveBo);

    Result<CarShopInfoVo> info(ShopInfoBo shopInfoBo);

    Result<IPage<CarShopInfoVo>> page(ShopPageBo shopPageBo);

    Result<Void> update(ShopUpdateBo shopUpdateBo);

    Result<Void> updateAdmin(ShopUpdateBo shopUpdateBo);

    Result<Void> delete(ShopInfoBo shopInfoBo);

    Result<Void> examine(ShopExamineBo shopExamineBo);

    Result<IndexDataVo> indexData(IndexDataBo indexDataBo);

    Result<ShopRevenueVo> revenue(ShopRevenueBo shopRevenueBo);

    Result<CarShop> userShop();

    List<ShopByModelGetVo> getByModelId(Long modelId,Integer isTake,Integer isBack);

    Result<IPage<CarShopIncomeDetail>> incomePage(ShopIncomePageBo shopIncomePageBo);
}
