package com.sqx.app.coupon.coupon.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.coupon.coupon.domain.bo.CouponPageBo;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 优惠券 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
public interface CouponMapper extends BaseMapper<Coupon> {

    IPage<CouponVo> pageInfo(Page<Coupon> initPage, @Param("param") CouponPageBo couponPageBo);
    IPage<CouponVo> pageInfo1(Page<Coupon> initPage, @Param("param") CouponPageBo couponPageBo);
}
