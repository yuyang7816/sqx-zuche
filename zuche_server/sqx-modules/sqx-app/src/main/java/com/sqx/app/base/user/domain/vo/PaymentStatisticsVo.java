package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author chengming
 * @since 2025/12/29
 */
@Data
public class PaymentStatisticsVo {

    @Schema(description = "总金额")
    private BigDecimal totalAmount;

    @Schema(description = "数据列表")
    private List<DataInfo> dataInfoList;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DataInfo {
        @Schema(description = "支付平台 1微信 2支付宝")
        private String platform;

        @Schema(description = "金额")
        private BigDecimal amount;
    }
}
