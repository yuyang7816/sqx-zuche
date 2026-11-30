package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/9/28
 */
@Data
public class UserStatisticsVo {

    /**
     * 总用户数
     */
    @Schema(description = "总用户数")
    private Long userCount;

    /**
     * 普通用户数
     */
    @Schema(description = "普通用户数")
    private Long normalUserCount;

    /**
     * 商户用户数
     */
    @Schema(description = "商户用户数")
    private Long wasteUserCount;

//    /**
//     * 会员用户数
//     */
//    @Schema(description = "会员用户数")
//    private Long vipUserCount;
}
