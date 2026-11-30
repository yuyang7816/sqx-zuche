package com.sqx.app.base.user.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @description：TODO
 * @author： liuduo
 * @create： 2026/4/15 9:41
 */
@Data
@Schema(description = "会员用户BO")
public class MemberUserBO {

    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;

    /**
     * 赠送会员天数
     */
    @Schema(description = "赠送会员天数")
    private Integer memberDays;

    /**
     * 操作类型 1开通会员  2取消会员
     */
    @Schema(description = "操作类型 1开通会员  2取消会员")
    private Integer operateType;

}
