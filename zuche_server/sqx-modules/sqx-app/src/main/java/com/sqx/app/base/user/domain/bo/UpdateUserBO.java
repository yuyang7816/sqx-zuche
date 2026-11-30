package com.sqx.app.base.user.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Data
public class UpdateUserBO {

    /**
     * 用户ID
     */
    @Schema(description = "用户id")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String userName;

    /**
     * 头像
     */
    @Schema(description = "头像")
    private String avatar;

    /**
     * 性别 1男 2女
     */
    @Schema(description = "性别 1男 2女")
    private Integer sex;

    /**
     * 年龄
     */
    @Schema(description = "年龄")
    private Integer age;

    /**
     * 微信小程序openid
     */
    @Schema(description = "微信小程序openid")

    private String openId;

    /**
     * 微信app openid
     */
    @Schema(description = "微信公众号openid")
    private String wxOpenId;

    /**
     * 密码
     */
    @Schema(description = "密码")
    private String password;

    /**
     * 苹果id
     */
    @Schema(description = "苹果id")
    private String appleId;

    /**
     * 手机类型 1安卓 2ios
     */
    @Schema(description = "手机类型 1安卓 2ios")
    private Integer sysPhone;

    /**
     * 状态 1正常 2禁用
     */
    @Schema(description = "状态 1正常 2禁用")
    private Integer status;

    /**
     * 来源 app 小程序 公众号
     */
    @Schema(description = "来源 app 小程序 公众号")
    private String platform;

    @Schema(description = "app推送id")
    private String clientId;

    /**
     * 邀请码
     */
    @Schema(description = "邀请码")
    private String invitationCode;

    /**
     * 上级邀请码
     */
    @Schema(description = "上级邀请码")
    @TableField("superior_invitation_code")
    private String superiorInvitationCode;

    /**
     * 邀请人的人上级
     */
    @Schema(description = "邀请人的人上级")
    @TableField("inviter_inviter_code")
    private String inviterInviterCode;

    /**
     * 积分
     */
    @Schema(description = "积分")
    private Integer points;

    /**
     * 类型 1增加 2减少
     */
    @Schema(description = "类型 1增加 2减少")
    private Integer type;

    @Schema(description = "下级抽佣比例")
    private String divideScale;

    @Schema(description = "二级抽佣比例")
    private String divideTwoScale;

}
