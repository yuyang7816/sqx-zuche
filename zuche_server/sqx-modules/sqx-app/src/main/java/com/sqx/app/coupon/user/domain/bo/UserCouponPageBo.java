package com.sqx.app.coupon.user.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-14 09:19:56
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserCouponPageBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "优惠券状态 0正常  1已使用  2已失效")
    private Integer status;
}
