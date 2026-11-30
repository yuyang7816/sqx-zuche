package com.sqx.app.coupon.coupon.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.coupon.coupon.domain.bo.*;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;

/**
 * 优惠券 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
public interface CouponService {

    void saveInfo(CouponSaveBo couponSaveBo);

    IPage<CouponVo> pageInfo(CouponPageBo couponPageBo);

    IPage<CouponVo> pageInfo1(CouponPageBo couponPageBo);

    CouponVo info(CouponInfoBo couponInfoBo);

    void updateInfo(CouponUpdateBo couponUpdateBo);

    void delete(CouponInfoBo couponInfoBo);

    void updateStatus(CouponUpdateStatusBo couponUpdateStatusBo);
}
