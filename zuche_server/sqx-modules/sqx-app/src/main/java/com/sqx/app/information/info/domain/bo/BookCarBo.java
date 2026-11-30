package com.sqx.app.information.info.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2024/9/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class BookCarBo extends PageParam {

    /**
     * 取车城市
     */
    @Schema(description = "取车城市")
    private String sourceCity;

    /**
     * 还车城市
     */
    @Schema(description = "还车城市")
    private String targetCity;

    /**
     * 取车地点
     */
    @Schema(description = "取车地点")
    private String sourceAddress;

    /**
     * 取车地点经度
     */
    @Schema(description = "取车地点经度")
    private Double lng;

    /**
     * 取车地点纬度
     */
    @Schema(description = "取车地点纬度")
    private Double lat;

    /**
     * 是否异地还车 1是 2否
     */
    @Schema(description = "是否异地还车 1是 2否")
    private Integer otherPlace;

    /**
     * 取车时间
     */
    @Schema(description = "取车时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime takeTime;

    /**
     * 还车时间
     */
    @Schema(description = "还车时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime backTime;

    /**
     * 是否上门取送 1是 2否
     */
    @Schema(description = "是否上门取送 1是 2否")
    private Integer called;

    /**
     * 品牌id
     */
    @Schema(description = "品牌id")
    private Long brandId;

    /**
     * 车辆种类id
     */
    @Schema(description = "车辆种类id")
    private Long typeId;

    /**
     * 排序字段 综合排序: create_time 价格: price 距离: distance
     */
    @Schema(description = "排序字段 综合排序: create_time 价格: price 距离: distance")
    private String sortBy;

    /**
     * 升序:asc 降序:desc
     */
    @Schema(description = "升序:asc 降序:desc")
    private String sortOrder;
}
