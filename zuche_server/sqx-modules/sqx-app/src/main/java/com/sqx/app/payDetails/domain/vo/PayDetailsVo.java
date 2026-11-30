package com.sqx.app.payDetails.domain.vo;

import com.sqx.app.payDetails.domain.entity.PayDetails;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/15
 */
@Data
public class PayDetailsVo extends PayDetails {

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "手机号")
    private String phone;
}
