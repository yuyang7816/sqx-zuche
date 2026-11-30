package com.sqx.app.information.info.domain.vo;

import com.sqx.app.information.info.domain.CarInformation;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BookCarVo extends CarInformation {
    /**
     * 店铺名称
     */
    @Schema(description = "店铺名称")
    private String shopName;

    /**
     * 距离
     */
    @Schema(description = "距离")
    private String distance;

}
