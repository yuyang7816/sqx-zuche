package com.sqx.app.payDetails.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/15
 */
@Data
public class PayDetailsPageBo extends PageParam {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "支付平台 1微信 2支付宝 5余额")
    private String platform;

    @Schema(description = "交易类型 H5 APP MWEB QRCODE")
    private String tradeType;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "第三方平台支付流水号")
    private String tradeNo;

    @Schema(description = "业务类型")
    private String businessType;

    @Schema(description = "0待支付 1支付成功 2失败 3退款")
    private Integer state;

    @Schema(description = "头像")
    private String avatar;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "开始时间")
    private String startTime;

    @Schema(description = "结束时间")
    private String endTime;
}
