package com.sqx.app.coupon.user.db.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.coupon.user.domain.bo.UserCouponPageBo;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.coupon.user.domain.vo.UserCouponVo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户优惠券表 服务类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
public interface IUserCouponService extends IService<UserCoupon> {

    IPage<UserCouponVo> pageInfo(Page<UserCoupon> initPage, UserCouponPageBo userCouponPageBo);

    long countUserCoupon(Long userId, Long couponId);

    BigDecimal sumAmount(Integer status, LocalDateTime startTime, LocalDateTime endTime);
}
