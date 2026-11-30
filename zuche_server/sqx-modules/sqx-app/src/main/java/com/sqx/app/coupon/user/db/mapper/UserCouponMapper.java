package com.sqx.app.coupon.user.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.coupon.user.domain.bo.UserCouponPageBo;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.coupon.user.domain.vo.UserCouponVo;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户优惠券表 Mapper 接口
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
public interface UserCouponMapper extends BaseMapper<UserCoupon> {

    IPage<UserCouponVo> pageInfo(Page<UserCoupon> initPage, @Param("param") UserCouponPageBo userCouponPageBo);

    BigDecimal sumAmount(@Param("status") Integer status,
                         @Param("startTime") LocalDateTime startTime,
                         @Param("endTime") LocalDateTime endTime);
}
