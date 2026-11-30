package com.sqx.app.coupon.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.user.domain.bo.*;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.coupon.user.domain.vo.UserCouponVo;
import com.sqx.common.core.domain.Result;

/**
 * 用户优惠券表 服务类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
public interface UserCouponService {

    void saveInfo(UserCouponSaveBo userCouponSaveBo);

    IPage<UserCouponVo> pageInfo(UserCouponPageBo userCouponPageBo);

    UserCouponVo info(UserCouponInfoBo userCouponInfoBo);

    void updateInfo(UserCouponUpdateBo userCouponUpdateBo);

    void delete(UserCouponInfoBo userCouponInfoBo);

    void updateStatus(UserCouponUpdateStatusBo userCouponUpdateStatusBo);

    void receive(UserCouponReceiveBo userCouponReceiveBo);

    Result integralExchange(UserCoupon userCoupon);

    Result giveUserCoupon(UserCouponSendBo userCouponSendBo);

    void giveCoupon(Coupon tbCoupon, Long userId);

}
