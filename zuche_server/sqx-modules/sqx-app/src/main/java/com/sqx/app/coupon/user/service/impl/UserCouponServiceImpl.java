package com.sqx.app.coupon.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.coupon.coupon.db.service.ICouponService;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.user.db.mapper.UserCouponMapper;
import com.sqx.app.coupon.user.db.service.IUserCouponService;
import com.sqx.app.coupon.user.domain.bo.*;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.coupon.user.domain.vo.UserCouponVo;
import com.sqx.app.coupon.user.enums.UserCouponStatus;
import com.sqx.app.coupon.user.service.UserCouponService;
import com.sqx.app.order.domain.entity.PointRecords;
import com.sqx.app.order.mapper.PointRecordsMapper;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 用户优惠券表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
@Slf4j
@Service
public class UserCouponServiceImpl implements UserCouponService {

    @Resource
    private IUserCouponService iUserCouponService;
    @Resource
    private ICouponService iCouponService;
    @Resource
    private UserMapper userMapper;

    @Resource
    private UserCouponMapper userCouponMapper;

    @Resource
    private PointRecordsMapper pointRecordsMapper;

    @Override
    public void saveInfo(UserCouponSaveBo userCouponSaveBo) {
        UserCoupon userCoupon = new UserCoupon();
        BeanUtils.copyProperties(userCouponSaveBo, userCoupon);
        userCoupon.setStatus(UserCouponStatus.ENABLED.getCode());

        iUserCouponService.save(userCoupon);
    }

    @Override
    public IPage<UserCouponVo> pageInfo(UserCouponPageBo userCouponPageBo) {
        Page<UserCoupon> initPage = PageUtil.initPage(userCouponPageBo.getPage(), userCouponPageBo.getLimit());

        IPage<UserCouponVo> voIPage = iUserCouponService.pageInfo(initPage, userCouponPageBo);
        return voIPage;
    }

    @Override
    public UserCouponVo info(UserCouponInfoBo userCouponInfoBo) {
        UserCoupon userCoupon = iUserCouponService.getById(userCouponInfoBo.getId());
        if (Objects.isNull(userCoupon)) {
            throw new BizException("信息不存在");
        }

        UserCouponVo vo = new UserCouponVo();
        BeanUtils.copyProperties(userCoupon, vo);
        return vo;
    }

    @Override
    public void updateInfo(UserCouponUpdateBo userCouponUpdateBo) {
        UserCoupon userCoupon = new UserCoupon();
        BeanUtils.copyProperties(userCouponUpdateBo, userCoupon);

        iUserCouponService.updateById(userCoupon);
    }

    @Override
    public void delete(UserCouponInfoBo userCouponInfoBo) {
        iUserCouponService.removeById(userCouponInfoBo.getId());
    }

    @Override
    public void updateStatus(UserCouponUpdateStatusBo userCouponUpdateStatusBo) {
        if (!checkCouponExistsById(userCouponUpdateStatusBo.getId())) {
            throw new BizException("用户优惠券不存在");
        }

        UpdateWrapper<UserCoupon> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserCoupon::getId, userCouponUpdateStatusBo.getId())
                .set(UserCoupon::getStatus, userCouponUpdateStatusBo.getStatus());

        iUserCouponService.update(updateWrapper);
    }

    @Override
    public void receive(UserCouponReceiveBo userCouponReceiveBo) {
        Coupon coupon = iCouponService.getById(userCouponReceiveBo.getCouponId());
        if (Objects.isNull(coupon)) {
            log.error("优惠券信息不存在: {}", userCouponReceiveBo.getCouponId());
            throw new BizException("优惠券信息不存在");
        }

        if (1 != coupon.getStatus()) {
            throw new BizException("优惠券当前不能领取");
        }

        if (0 != coupon.getLimitCount()) {
            long count = iUserCouponService.countUserCoupon(userCouponReceiveBo.getUserId(), userCouponReceiveBo.getCouponId());
            if (count > coupon.getLimitCount()) {
                throw new BizException("已达最大领取次数");
            }
        }

        UserCoupon userCoupon = new UserCoupon();
        userCoupon.setUserId(userCouponReceiveBo.getUserId());
        userCoupon.setCouponId(userCouponReceiveBo.getCouponId());
        userCoupon.setCouponName(coupon.getName());
        userCoupon.setCouponImg(coupon.getPic());
        userCoupon.setAmount(coupon.getAmount());
        userCoupon.setMinAmount(coupon.getMinAmount());
        userCoupon.setStatus(0);
        userCoupon.setExpireDay(coupon.getExpireDay());
        userCoupon.setExpireTime(LocalDateTime.now().plusDays(coupon.getExpireDay()));
        iUserCouponService.save(userCoupon);
    }

    @Override
    public Result integralExchange(UserCoupon userCoupon) {
        UserEntity user = userMapper.selectById(userCoupon.getUserId());
        if (user == null) {
            return Result.failed("用户不存在，请重新登录！");
        }
        Coupon coupon = iCouponService.getById(userCoupon.getCouponId());
        if (coupon == null) {
            return Result.failed("优惠券不存在！");
        }
        if (coupon.getStatus() != 1) {
            return Result.failed("当前优惠券未启用或已过期，请选择其他！");
        }
        if (coupon.getIssueType() != 2) {
            return Result.failed("该优惠券不是积分优惠券，请重新选择！");
        }
        Long count = userCouponMapper.selectCount(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getUserId, user.getUserId()));
        if (coupon.getLimitCount() != 0 && coupon.getPerUserLimit() < count) {
            return Result.failed("您已达到最大领取数量");
        }
        Integer userPoints = user.getPoints();
        Integer requiredPoints = coupon.getRequiredPoints();
        if (userPoints < requiredPoints) {
            return Result.failed("积分不足，当前积分：" + userPoints + "，需要：" + requiredPoints);
        }
        user.setPoints(user.getPoints() - coupon.getRequiredPoints());
        int result = userMapper.updateById(user);
        if (result > 0) {
            UserCoupon userCoupons = new UserCoupon();
            userCoupons.setUserId(user.getUserId());
            userCoupons.setCouponId(coupon.getId());
            userCoupons.setCreateTime(LocalDateTime.now());
            userCoupons.setCouponName(coupon.getName());
            userCoupons.setCouponImg(coupon.getPic());
            userCoupons.setAmount(coupon.getAmount());
            userCoupons.setMinAmount(coupon.getMinAmount());
            userCoupons.setExpireDay(coupon.getExpireDay());
            userCoupons.setExpireTime(LocalDateTime.now().plusDays(coupon.getExpireDay()));
            userCoupons.setStatus(0);
            userCouponMapper.insert(userCoupons);

            PointRecords pointRecords = new PointRecords();
            pointRecords.setUserId(user.getUserId());
            pointRecords.setPointsAmount(coupon.getRequiredPoints());
            pointRecords.setPointDescription("兑换优惠券");
            pointRecords.setPointsType(2);
            pointRecords.setCreateTime(LocalDateTime.now());
            pointRecordsMapper.insert(pointRecords);
            return Result.success();
        }
        return Result.failed("积分使用失败！");
    }

    @Override
    public Result giveUserCoupon(UserCouponSendBo userCouponSendBo) {
        Coupon coupon = iCouponService.getById(userCouponSendBo.getCouponId());
        if (coupon == null) {
            return Result.failed("优惠券不存在！");
        }
        if (coupon.getStatus() != 1) {
            return Result.failed("当前优惠券未启用或已过期，请选择其他！");
        }
        String[] userIds = userCouponSendBo.getUserIds().trim().split(",");
        for (String userId : userIds) {
            giveCoupon(coupon, Long.valueOf(userId));
        }
        return Result.success();
    }

    @Override
    public void giveCoupon(Coupon coupon, Long userId) {
        UserCoupon userCoupon = new UserCoupon();
        BeanUtils.copyProperties(coupon, userCoupon);
        userCoupon.setId(null);
        userCoupon.setUserId(userId);
        userCoupon.setCreateTime(LocalDateTime.now());
        userCoupon.setCouponId(coupon.getId());
        if (coupon.getExpireDay() != null && coupon.getExpireDay() > 0) {
            userCoupon.setExpireTime(LocalDateTime.now().plusDays(coupon.getExpireDay()));
            userCoupon.setExpireDay(coupon.getExpireDay());
        } else {
            userCoupon.setExpireDay(0);
        }
        userCoupon.setStatus(0);
        if (coupon.getName() != null) {
            userCoupon.setCouponName(coupon.getName());
        }
        if (coupon.getPic() != null) {
            userCoupon.setCouponImg(coupon.getPic());
        }
        userCouponMapper.insert(userCoupon);
    }

    private boolean checkCouponExistsById(Long id) {
        QueryWrapper<UserCoupon> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserCoupon::getId, id);
        return iUserCouponService.exists(queryWrapper);
    }
}
