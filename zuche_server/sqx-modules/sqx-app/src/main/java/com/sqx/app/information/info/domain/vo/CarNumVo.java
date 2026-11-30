package com.sqx.app.information.info.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/14
 */
@Data
public class CarNumVo {

    /**
     * 全部车辆数
     */
    @Schema(description = "全部车辆数")
    private Long allNum;

    /**
     * 剩余车辆数
     */
    @Schema(description = "剩余车辆数")
    private Long surplusNum;
}
