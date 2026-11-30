package com.sqx.app.coupon.user.db.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.coupon.user.db.mapper.UserCouponMapper;
import com.sqx.app.coupon.user.db.service.IUserCouponService;
import com.sqx.app.coupon.user.domain.bo.UserCouponPageBo;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.coupon.user.domain.vo.UserCouponVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户优惠券表 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
@Service
public class IUserCouponServiceImpl extends ServiceImpl<UserCouponMapper, UserCoupon> implements IUserCouponService {

    @Resource
    private UserCouponMapper userCouponMapper;

    @Override
    public IPage<UserCouponVo> pageInfo(Page<UserCoupon> initPage, UserCouponPageBo userCouponPageBo) {
        return userCouponMapper.pageInfo(initPage, userCouponPageBo);
    }

    @Override
    public long countUserCoupon(Long userId, Long couponId) {
        LambdaQueryWrapper<UserCoupon> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper
                .eq(UserCoupon::getUserId, userId)
                .eq(UserCoupon::getCouponId, couponId);

        return this.count(queryWrapper);
    }

    @Override
    public BigDecimal sumAmount(Integer status, LocalDateTime startTime, LocalDateTime endTime) {
        return this.baseMapper.sumAmount(status, startTime, endTime);
    }
}
