package com.sqx.app.base.user.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 车辆状态分布
 */
@Data
public class VehicleStatisticsVo {

    @Schema(description = "车辆总数")
    private Long total;

    @Schema(description = "状态分布列表")
    private List<Item> list;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Item {
        @Schema(description = "状态名称")
        private String name;

        @Schema(description = "数量")
        private Long value;
    }
}
