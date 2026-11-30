package com.sqx.app.coupon.coupon.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.coupon.coupon.db.mapper.CouponMapper;
import com.sqx.app.coupon.coupon.db.service.ICouponService;
import com.sqx.app.coupon.coupon.domain.bo.CouponPageBo;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 优惠券 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
@Service
public class ICouponServiceImpl extends ServiceImpl<CouponMapper, Coupon> implements ICouponService {

    @Resource
    private CouponMapper couponMapper;

    @Override
    public IPage<CouponVo> pageInfo(Page<Coupon> initPage, CouponPageBo couponPageBo) {
        return couponMapper.pageInfo(initPage, couponPageBo);
    }

    @Override
    public IPage<CouponVo> pageInfo1(Page<Coupon> initPage, CouponPageBo couponPageBo) {
        return couponMapper.pageInfo1(initPage, couponPageBo);
    }
}
