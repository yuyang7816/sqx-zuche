package com.sqx.app.order.domain.vo;

import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.entity.ModifyLease;
import com.sqx.app.order.domain.entity.RenewInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author chengming
 * @since 2024/9/19
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class OrderInfoVo extends CarOrder {

    /**
     * 车辆型号
     */
    @Schema(description = "车辆型号")
    private String modelName;

    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long orderId;

    /**
     * 车辆信息
     */
    @Schema(description = "车辆信息")
    private InformationInfoVo carInformation;

    /**
     * 用户信息
     */
    @Schema(description = "用户信息")
    private UserEntity userInfo;

    /**
     * 续租信息列表
     */
    @Schema(description = "续租信息列表")
    private List<RenewInfo> renewInfoList;

    /**
     * 修改租期信息列表
     */
    @Schema(description = "修改租期信息的列表")
    private List<ModifyLease> modifyLeaseList;

}
