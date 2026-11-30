package com.sqx.app.order.domain.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.app.verifySheet.domain.CarVerifySheet;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单
 * @TableName car_order
 */
@TableName(value ="car_order")
@Data
public class CarOrder implements Serializable {
    /**
     * 订单id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 订单号
     */
    @TableField(value = "order_no")
    private String orderNo;

    /**
     * 订单类型 1租车订单 2延时订单
     */
    @TableField(value = "order_type")
    private Integer orderType;

    /**
     * 订单状态 1待支付 2待取车 3进行中 4已还车  5已完成 最晚上传违章信息已过期 7已取消
     */
    @TableField(value = "order_status")
    private Integer orderStatus;

    /**
     * 用户id
     */
    @TableField(value = "user_id")
    private Long userId;

    /**
     * 店铺id
     */
    @TableField(value = "shop_id")
    private Long shopId;

    /**
     * 车辆id
     */
    @TableField(value = "car_info_id")
    private Long carInfoId;

    /**
     * 优惠券id
     */
    @TableField(value = "coupon_id")
    private Long couponId;

    /**
     * 取车时间
     */
    @TableField(value = "take_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime takeTime;

    /**
     * 还车时间
     */
    @TableField(value = "back_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime backTime;

    /**
     * 取车地点
     */
    @TableField(value = "take_address")
    private String takeAddress;

    /**
     * 还车地点
     */
    @TableField(value = "back_address")
    private String backAddress;

    /**
     * 租车费用
     */
    @TableField(value = "lease_price")
    private BigDecimal leasePrice;

    /**
     * 基础服务费
     */
    @TableField(value = "service_charge_price")
    private BigDecimal serviceChargePrice;

    /**
     * 订单原价
     */
    @TableField(value = "price")
    private BigDecimal price;

    /**
     * 订单实付价格
     */
    @TableField(value = "actual_price")
    private BigDecimal actualPrice;

    /**
     * 车辆押金
     */
    @TableField(value = "deposit_price")
    private BigDecimal depositPrice;

    /**
     * 违章押金
     */
    @TableField(value = "violation_rule_deposit_price")
    private BigDecimal violationRuleDepositPrice;

    /**
     * 支付方式 1微信app 2微信H5 3微信小程序 4支付宝app 5支付宝H5 6paypal 7stripe-H5 8stripe-App 9余额
     */
    @TableField(value = "pay_type")
    private Integer payType;

    /**
     * 支付时间
     */
    @TableField(value = "pay_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 旧订单id
     */
    private Long oldOrderId;

    /**
     * 用车人信息id
     */
    @Schema(description = "用车人信息id")
    private Long userInfoId;

    /**
     * 用车人姓名
     */
    @Schema(description = "用车人姓名")
    private String renterName;

    /**
     * 用车人手机号
     */
    @Schema(description = "用车人手机号")
    private String renterPhone;

    /**
     * 用车人身份证号
     */
    @Schema(description = "用车人身份证号")
    private String renterIdentity;

    /**
     * 合同上传路径
     */
    @Schema(description = "合同上传路径")
    private String contractUrl;

    /**
     * 违章金额
     */
    @Schema(description = "违章金额")
    private BigDecimal fineAmount;

    /**
     * 违章信息图片
     */
    @Schema(description = "违章信息图片")
    private String fineUrl;

    /**
     * 审核是否通过：1通过 2拒绝  3待审核
     */
    @Schema(description = "审核是否通过：1通过 2拒绝  3待审核")
    @TableField(value = "is_approval")
    private Integer isApproval;

    /**
     * 修改的取车地点
     */
    @Schema(description = "修改的取车地点")
    @TableField(value = "update_take_address")
    private String updateTakeAddress;

    /**
     * 修改的还车地点
     */
    @Schema(description = "修改的还车地点")
    @TableField(value = "update_back_address")
    private String updateBackAddress;

    /**
     * 取车经度
     */
    @Schema(description = "取车经度")
    @TableField(value = "take_lng")
    private String takeLng;

    /**
     * 取车纬度
     */
    @Schema(description = "取车纬度")
    @TableField(value = "take_lat")
    private String takeLat;

    /**
     * 修改的取车经度
     */
    @Schema(description = "修改的取车经度")
    @TableField(value = "update_take_lng")
    private String updateTakeLng;

    /**
     * 修改的取车纬度
     */
    @Schema(description = "修改的取车纬度")
    @TableField(value = "update_take_lat")
    private String updateTakeLat;

    /**
     * 还车经度
     */
    @Schema(description = "还车经度")
    @TableField(value = "back_lng")
    private String backLng;

    /**
     * 还车纬度
     */
    @Schema(description = "还车纬度")
    @TableField(value = "back_lat")
    private String backLat;

    /**
     * 修改还车的经度
     */
    @Schema(description = "修改还车的经度")
    @TableField(value = "update_back_lng")
    private String updateBackLng;

    /**
     * 修改还车的纬度
     */
    @Schema(description = "修改还车的纬度")
    @TableField(value = "update_back_lat")
    private String updateBackLat;

    /**
     * 扣除的押金
     */
    @Schema(description = "扣除的押金")
    @TableField(value = "deduct_deposit")
    private BigDecimal deductDeposit;

    /**
     * 租借天数
     */
    @Schema(description = "租借天数")
    private Integer rentDays;

    /**
     * 审核备注
     */
    @Schema(description = "审核备注")
    private String remark;

    /**
     * 用户邮箱
     */
    @Schema(description = "用户邮箱")
    private String userEmail;

    /**
     * 是否上门取送：1是 2否
     */
    @Schema(description = "是否上门取送：1是 2否")
    private Integer isTake;

    /**
     * 是否异地还车：1是 2否
     */
    @Schema(description = "是否异地还车：1是 2否")
    private Integer isBack;

    /**
     * 是否已支付：1是 2否
     */
    @Schema(description = "是否已支付：1是 2否")
    @TableField(value = "order_is_pay")
    private Integer orderIsPay;

    /**
     * 是否评论 1是 2否
     */
    @TableField(value = "is_comment")
    @Schema(description = "是否评论 1是 2否")
    private Integer isComment;

    /**
     * 是否开票 1=未开票 2=开票中 3=已开票
     */
    @TableField(value = "is_invoice")
    @Schema(description = "是否开票 1=未开票 2=开票中 3=已开票")
    private Integer isInvoice;

    /**
     * 店铺名称
     */
    @Schema(description = "店铺名称")
    private String shopName;

    /**
     * 车型名称
     */
    @Schema(description = "车型名称")
    private String modelName;

    /**
     * 车的品牌名称
     */
    @Schema(description = "车的品牌名称")
    private String brandName;

    /**
     * 是否已上传取车验车单 1是
     */
    @Schema(description = "是否已上传取车验车单 1是")
    @TableField(exist = false)
    private Integer isCheck;

    /**
     * 是否已上传还车验车单 1是
     */
    @Schema(description = "是否已上传还车验车单 1是")
    @TableField(exist = false)
    private Integer isCheckBack;

    /**
     * 下单用户名称
     */
    @Schema(description = "下单用户名称")
    @TableField(exist = false)
    private String userName;

    /**
     * 优惠券金额
     */
    @Schema(description = "优惠券金额")
    @TableField(value = "coupon_money")
    private BigDecimal couponMoney;

    /**
     * 平台佣金
     */
    @Schema(description = "平台佣金")
    @TableField(value = "platform_commission")
    private BigDecimal platformCommission;

    /**
     * 验车单列表
     */
    @Schema(description = "验车单列表")
    @TableField(exist = false)
    private List<CarVerifySheet> verifySheetList;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}