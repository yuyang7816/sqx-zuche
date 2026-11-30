package com.sqx.app.coupon.coupon.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.coupon.coupon.db.service.ICouponService;
import com.sqx.app.coupon.coupon.domain.bo.*;
import com.sqx.app.coupon.coupon.domain.entity.Coupon;
import com.sqx.app.coupon.coupon.domain.vo.CouponVo;
import com.sqx.app.coupon.coupon.enums.CouponStatus;
import com.sqx.app.coupon.coupon.service.CouponService;
import com.sqx.app.coupon.user.db.service.IUserCouponService;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Objects;

/**
 * 优惠券 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:44
 */
@Service
public class CouponServiceImpl implements CouponService {

    @Resource
    private ICouponService iCouponService;
    @Resource
    private IUserCouponService iUserCouponService;

    @Override
    public void saveInfo(CouponSaveBo couponSaveBo) {
        Coupon coupon = new Coupon();
        BeanUtils.copyProperties(couponSaveBo, coupon);
        coupon.setStatus(CouponStatus.ENABLED.getCode());

        iCouponService.save(coupon);
    }

    @Override
    public IPage<CouponVo> pageInfo(CouponPageBo couponPageBo) {
        Page<Coupon> initPage = PageUtil.initPage(couponPageBo.getPage(), couponPageBo.getLimit());

        IPage<CouponVo> voIPage = iCouponService.pageInfo(initPage, couponPageBo);
        return voIPage;
    }

    @Override
    public IPage<CouponVo> pageInfo1(CouponPageBo couponPageBo) {
        Page<Coupon> initPage = PageUtil.initPage(couponPageBo.getPage(), couponPageBo.getLimit());

        IPage<CouponVo> voIPage = iCouponService.pageInfo1(initPage, couponPageBo);
        return voIPage;
    }

    @Override
    public CouponVo info(CouponInfoBo couponInfoBo) {
        Coupon coupon = iCouponService.getById(couponInfoBo.getId());
        if (Objects.isNull(coupon)) {
            throw new BizException("信息不存在");
        }

        CouponVo vo = new CouponVo();
        BeanUtils.copyProperties(coupon, vo);
        return vo;
    }

    @Override
    public void updateInfo(CouponUpdateBo couponUpdateBo) {
        Coupon coupon = new Coupon();
        BeanUtils.copyProperties(couponUpdateBo, coupon);

        iCouponService.updateById(coupon);
    }

    @Override
    public void delete(CouponInfoBo couponInfoBo) {
        iCouponService.removeById(couponInfoBo.getId());
    }

    @Override
    public void updateStatus(CouponUpdateStatusBo couponUpdateStatusBo) {
        if (!checkCouponExistsById(couponUpdateStatusBo.getId())) {
            throw new BizException("优惠券不存在");
        }

        UpdateWrapper<Coupon> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(Coupon::getId, couponUpdateStatusBo.getId())
                .set(Coupon::getStatus, couponUpdateStatusBo.getStatus());

        iCouponService.update(updateWrapper);
    }

    private boolean checkCouponExistsById(Long id) {
        QueryWrapper<Coupon> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Coupon::getId, id);

        return iCouponService.exists(queryWrapper);
    }
}
