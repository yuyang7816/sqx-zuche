package com.sqx.app.base.user.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.oss.ClientException;
import com.aliyuncs.CommonRequest;
import com.aliyuncs.CommonResponse;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.profile.DefaultProfile;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.getui.push.v2.sdk.ApiHelper;
import com.getui.push.v2.sdk.GtApiConfiguration;
import com.getui.push.v2.sdk.api.PushApi;
import com.getui.push.v2.sdk.common.ApiResult;
import com.getui.push.v2.sdk.dto.req.Audience;
import com.getui.push.v2.sdk.dto.req.message.PushChannel;
import com.getui.push.v2.sdk.dto.req.message.PushDTO;
import com.getui.push.v2.sdk.dto.req.message.PushMessage;
import com.getui.push.v2.sdk.dto.req.message.android.AndroidDTO;
import com.getui.push.v2.sdk.dto.req.message.android.GTNotification;
import com.getui.push.v2.sdk.dto.req.message.android.ThirdNotification;
import com.getui.push.v2.sdk.dto.req.message.android.Ups;
import com.getui.push.v2.sdk.dto.req.message.harmony.HarmonyDTO;
import com.getui.push.v2.sdk.dto.req.message.harmony.HarmonyNotification;
import com.getui.push.v2.sdk.dto.req.message.ios.Alert;
import com.getui.push.v2.sdk.dto.req.message.ios.Aps;
import com.getui.push.v2.sdk.dto.req.message.ios.IosDTO;
import com.github.qcloudsms.SmsSingleSender;
import com.github.qcloudsms.SmsSingleSenderResult;
import com.github.qcloudsms.httpclient.HTTPException;
import com.sqx.app.authentication.db.service.IUserAuthenticationService;
import com.sqx.app.base.enums.AppError;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.user.db.mapper.MsgMapper;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.db.mapper.UserMoneyDetailsMapper;
import com.sqx.app.base.user.db.service.IUserService;
import com.sqx.app.base.user.domain.bo.*;
import com.sqx.app.base.user.domain.entity.Msg;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.domain.vo.UserVo;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.base.utils.SenInfoCheckUtil;
import com.sqx.app.base.verifyCode.service.VerifyCodeService;
import com.sqx.app.coupon.user.db.mapper.UserCouponMapper;
import com.sqx.app.coupon.user.domain.entity.UserCoupon;
import com.sqx.app.vip.plan.db.mapper.VipPlanMapper;
import com.sqx.app.vip.plan.domain.entity.VipPlan;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.Md5Utils;
import com.sqx.common.mybatis.utils.PageUtil;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import com.sqx.app.base.user.db.service.UserMoneyDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Resource
    private IUserService iUserService;

    @Resource
    private UserMapper baseMapper;

    @Resource
    private MsgMapper msgMapper;

    @Resource
    private VerifyCodeService verifyCodeService;
    @Resource
    private IUserAuthenticationService iUserAuthenticationService;

    @Resource
    private SysConfigDao sysConfigDao;

    @Resource
    private UserCouponMapper userCouponMapper;

    @Resource
    private UserWalletMapper userWalletMapper;

    @Resource
    private VipPlanMapper vipPlanMapper;

    @Resource
    private UserWalletTransactionMapper userWalletTransactionMapper;

    @Resource
    private MessagesMapper messagesMapper;

    @Resource
    private UserMoneyDetailsService detailsService;

    @Resource
    private UserMoneyDetailsMapper detailsMapper;

    @Override
    public Result<UserVo> info(Long userId) {
        UserEntity userEntity = iUserService.getById(userId);
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.USER_NOT_FOUND);
        }

        UserVo vo = new UserVo();
        BeanUtils.copyProperties(userEntity, vo);

        // 是否认证
        boolean authentication = iUserAuthenticationService.isAuthentication(userId);
        vo.setIsAuthentication(authentication);

        // 用户钱包
        UserWallet userWallet = userWalletMapper.selectOne(new QueryWrapper<UserWallet>().eq("user_id", userId));
        vo.setWallet(userWallet.getAmount());
        return Result.success(vo);
    }

    @Override
    public Result<Void> forgetPassword(ForgetPasswordBO forgetPasswordBO) {
        UserEntity userEntity = iUserService.getById(forgetPasswordBO.getUserId());
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.USER_NOT_FOUND);
        }

        if (!verifyCodeService.verify(userEntity.getPhone(), forgetPasswordBO.getCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        iUserService.update(new UserEntity(), new LambdaUpdateWrapper<UserEntity>()
                .eq(UserEntity::getUserId, forgetPasswordBO.getUserId())
                .set(UserEntity::getPassword, DigestUtils.md5Hex(forgetPasswordBO.getPassword()))
        );

        return Result.success();
    }

    @Override
    public Page<UserEntity> list(ListUserBO listUserBO) {
        Page<UserEntity> initPage = PageUtil.initPage(listUserBO.getPage(), listUserBO.getLimit());

        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(StringUtils.isNotBlank(listUserBO.getPhone()), UserEntity::getPhone, listUserBO.getPhone())
                .eq(StringUtils.isNotBlank(listUserBO.getUsername()), UserEntity::getUserName, listUserBO.getUsername())
                .eq(Objects.nonNull(listUserBO.getStatus()), UserEntity::getStatus, listUserBO.getStatus())
                .eq(Objects.nonNull(listUserBO.getUserType()), UserEntity::getUserType, listUserBO.getUserType())
                .eq(Objects.nonNull(listUserBO.getMember()), UserEntity::getIsVip, listUserBO.getMember())
                .like(StringUtils.isNotBlank(listUserBO.getInvitationCode()),UserEntity::getInvitationCode, listUserBO.getInvitationCode())
                .like(StringUtils.isNotBlank(listUserBO.getSuperiorInvitationCode()),UserEntity::getSuperiorInvitationCode, listUserBO.getSuperiorInvitationCode())
                .orderByDesc(UserEntity::getCreateTime);

        return iUserService.page(initPage, queryWrapper);
    }

    @Override
    public void update(UpdateUserBO updateUserBO) {
        UserEntity userEntity = new UserEntity();
        BeanUtils.copyProperties(updateUserBO, userEntity);
        iUserService.updateById(userEntity);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(DeleteUserBO deleteUserBO) {
        iUserService.removeById(deleteUserBO.getUserId());

        // 其他需要删除的信息
    }

    @Override
    public void pushToSingle(String title, String content, String clientId) {
        try {
            if (StringUtils.isNotEmpty(clientId)) {
                UserEntity userEntity = baseMapper.selectOne(new QueryWrapper<UserEntity>().eq("clientid", clientId));
                GtApiConfiguration apiConfiguration = new GtApiConfiguration();
                //填写应用配置
                apiConfiguration.setAppId(sysConfigDao.queryByKey("app_push_app_id").getParamValue());
                apiConfiguration.setAppKey(sysConfigDao.queryByKey("app_push_app_key").getParamValue());
                apiConfiguration.setMasterSecret(sysConfigDao.queryByKey("app_push_master_secret").getParamValue());
                // 接口调用前缀，请查看文档: 接口调用规范 -> 接口前缀, 可不填写appId
                apiConfiguration.setDomain("https://restapi.getui.com/v2/");
                // 实例化ApiHelper对象，用于创建接口对象
                ApiHelper apiHelper = ApiHelper.build(apiConfiguration);
                // 创建对象，建议复用。目前有PushApi、StatisticApi、UserApi
                PushApi pushApi = apiHelper.creatApi(PushApi.class);
                //根据cid进行单推
                PushDTO<Audience> pushDTO = new PushDTO<Audience>();
                // 设置推送参数
                pushDTO.setRequestId(System.currentTimeMillis() + "");
                PushMessage pushMessage = new PushMessage();
                if (userEntity == null || userEntity.getSysPhone() == null || userEntity.getSysPhone() == 1) {
                    //安卓推送
                    GTNotification notification = new GTNotification();
                    pushDTO.setPushMessage(pushMessage);
                    // 配置通知栏图标
                    notification.setLogo(sysConfigDao.queryByKey("sys_h5_domain").getParamValue() + "/logo.png"); //配置通知栏图标，需要在客户端开发时嵌入，默认为push.png
                    // 配置通知栏网络图标
                    notification.setLogoUrl(sysConfigDao.queryByKey("sys_h5_domain").getParamValue() + "/logo.png");
                    notification.setTitle(title);
                    notification.setBody(content);
                    notification.setClickType("startapp");
                    notification.setUrl(sysConfigDao.queryByKey("app_push_app_id").getParamValue());
                    notification.setChannelLevel("3");
                    pushMessage.setNotification(notification);

                    PushChannel pushChannel = new PushChannel();
                    AndroidDTO androidDTO = new AndroidDTO();
                    Ups ups = new Ups();
                    ThirdNotification thirdNotification = new ThirdNotification();
                    thirdNotification.setTitle(title);
                    thirdNotification.setBody(content);
                    thirdNotification.setClickType("startapp");
                    ups.setNotification(thirdNotification);
                    Map<String, Map<String, Object>> options = new HashMap<>();
                    Map<String, Object> hw = new HashMap<>();
                    hw.put("/message/android/notification/badge/class", "pages/index/index");
                    hw.put("/message/android/notification/badge/add_num", 1);
                    hw.put("/message/android/notification/badge/set_num", 1);

                    hw.put("/message/android/notification/image", sysConfigDao.queryByKey("sys_h5_domain").getParamValue() + "/logo.png");
                    hw.put("/message/android/notification/style", 0);
                    hw.put("/message/android/notification/big_title", title);
                    hw.put("/message/android/notification/big_body", content);
                    hw.put("/message/android/category", "IM");

                    hw.put("/message/android/notification/default_sound", false);
                    hw.put("/message/android/notification/sound", "");
                    hw.put("/message/android/notification/importance", "NORMAL");

                    hw.put("/message/android/ttl", "86400s");
                    options.put("HW", hw);

                    Map<String, Object> ry = new HashMap<>();
                    ry.put("/android/notification/badge/addNum", 1);
                    ry.put("/android/notification/badge/setNum", 1);
                    ry.put("/android/notification/badge/badgeClass", "pages/index/index");

//        ry.put("/android/notification/icon","https://zbb.dailianbao.net/logo.png");
                    ry.put("/android/notification/image", sysConfigDao.queryByKey("sys_h5_domain").getParamValue() + "/logo.png");
                    ry.put("/android/notification/style", "pages/index/index");
                    ry.put("/android/notification/importance", "NORMAL");
                    ry.put("/android/ttl", "86400s");
                    options.put("HO", ry);

                    Map<String, Object> xm = new HashMap<>();
                    xm.put("/extra.channel_id", 142840);
                    xm.put("/extra.locale", "zh_CN");
                    xm.put("/time_to_live", 86400000);
                    options.put("XM", xm);

                    Map<String, Object> OP = new HashMap<>();
                    Map<String, Object> OPG = new HashMap<>();
                    OP.put("/channel_id", "push_oplus_category_content");
                    OPG.put("/channel_id", "push_oplus_category_content");
                    OP.put("/category", "SOCIAL");
                    OP.put("/notify_level", 1);
                    OP.put("/app_message_id", UUID.randomUUID().toString());
                    OPG.put("/app_message_id", UUID.randomUUID().toString());
                    OP.put("/style", 1);
//                    OP.put("/small_picture_id",1);
                    OP.put("/off_line", true);
                    OP.put("/off_line_ttl", 86400);
                    OPG.put("/off_line", true);
                    OPG.put("/off_line_ttl", 86400);
                    options.put("OP", OP);
                    options.put("OPG", OPG);

                    Map<String, Object> VV = new HashMap<>();
                    VV.put("/category", "systemId");
                    VV.put("/notifyType", 4);
                    VV.put("/networkType", -1);
                    VV.put("/timeToLive", 86400);
                    options.put("VV", VV);

                    Map<String, Object> MZ = new HashMap<>();
                    MZ.put("/noticeMsgType", 0);
                    options.put("MZ", MZ);

                    ups.setOptions(options);
                    androidDTO.setUps(ups);
                    pushChannel.setAndroid(androidDTO);
                    HarmonyDTO harmony = new HarmonyDTO();
                    HarmonyNotification harmonyNotification = new HarmonyNotification();
                    harmonyNotification.setTitle(title);
                    harmonyNotification.setBody(content);
                    harmonyNotification.setClickType("startapp");
                    harmonyNotification.setCategory("IM");
                    harmony.setNotification(harmonyNotification);

                    Map<String, Map<String, Object>> harmonyOptions = new HashMap<>();
                    Map<String, Object> hwHarmony = new HashMap<>();
                    //{"addNum":1}
                    JSONObject badge = new JSONObject();
                    badge.put("addNum", 1);
                    hwHarmony.put("/payload/notification/badge", badge);
                    hwHarmony.put("/payload/notification/image", sysConfigDao.queryByKey("sys_h5_domain").getParamValue() + "/logo.png");
                    hwHarmony.put("/payload/notification/style", 0);
                    hwHarmony.put("/payload/notification/inboxContent", badge);
                    harmonyOptions.put("HW", hwHarmony);
                    harmony.setOptions(harmonyOptions);
                    pushChannel.setHarmony(harmony);
                    ;


                    pushDTO.setPushChannel(pushChannel);


                } else {
                    pushMessage.setTransmission(title);
                    pushDTO.setPushMessage(pushMessage);
                    PushChannel pushChannel = new PushChannel();
                    IosDTO iosDTO = new IosDTO();
                    Aps aps = new Aps();
                    Alert alert = new Alert();
                    alert.setTitle(title);
                    alert.setBody(content);
                    aps.setAlert(alert);
                    aps.setSound("default");
                    iosDTO.setAps(aps);
                    pushChannel.setIos(iosDTO);
                    pushDTO.setPushChannel(pushChannel);
                }
                // 设置接收人信息
                Audience audience = new Audience();
                audience.addCid(clientId);
                pushDTO.setAudience(audience);
                // 进行cid单推
                ApiResult<Map<String, Map<String, String>>> apiResult = pushApi.pushToSingleByCid(pushDTO);
                if (apiResult.isSuccess()) {
                    // success
                    log.error("消息推送成功：" + apiResult.getData());
                } else {
                    // failed
                    log.error("消息推送成功失败：code:" + apiResult.getCode() + ", msg: " + apiResult.getMsg());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("消息推送异常：" + e.getMessage(), e);
        }
    }

    @Override
    public Result sendMsg(String phone, String state) {
        int code = (int) ((Math.random() * 9 + 1) * 100000);
        System.out.println("sendMsg code is " + code);
        SmsSingleSenderResult result = null;
        if (phone != null) {
            SysConfigEntity three = sysConfigDao.queryByKey("sms_platform");
            //默认使用腾讯云
            if (three == null || "1".equals(three.getParamValue())) {
                //腾讯云短信发送
                return sendMsgTencent(phone, state, code);
            } else if ("2".equals(three.getParamValue())) {
                //阿里云短信发送
                return sendMsgAlibaba(phone, state, code);
            } else {
                return sendMsgDXB(phone, state, code);
            }
        }
        return Result.failed("验证码类型错误！");
    }

    @Override
    public Result homePageCount(Long userId) {
        Map<String, Object> map = new HashMap<>();
        // 获取用户余额
        UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userId));
        map.put("balance", userWallet.getAmount() == null ? BigDecimal.ZERO : userWallet.getAmount());
        // 获取用户优惠券数量
        map.put("couponCount", userCouponMapper.selectCount(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getUserId, userId)
                .eq(UserCoupon::getStatus, 0)));
        // 获取用户积分
        UserEntity user = baseMapper.selectById(userId);
        map.put("points", user.getPoints());
        return Result.success(map);
    }

    @Override
    public Result balanceOpenMember(Long userId, Long vipId) {
        UserEntity user = baseMapper.selectById(userId);
        if (Objects.isNull(user)) {
            return Result.failed("用户不存在，请重新登录！");
        }
        VipPlan vipPlan = vipPlanMapper.selectById(vipId);
        if (Objects.isNull(vipPlan)) {
            return Result.failed("该会员套餐不存在！");
        }
        if (user.getUserType() == 2){
            return Result.failed("商户不能购买会员");
        }
        UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userId));
        if (userWallet == null) {
            userWallet = new UserWallet();
            userWallet.setUserId(userId);
            userWallet.setAmount(BigDecimal.ZERO);
            userWallet.setCreateTime(LocalDateTime.now());
            userWallet.setShopAmount(BigDecimal.ZERO);
            userWalletMapper.insert(userWallet);
        }
        if (userWallet.getAmount().compareTo(vipPlan.getAmount()) < 0) {
            return Result.failed("余额不足！");
        }
        userWallet.setAmount(userWallet.getAmount().subtract(vipPlan.getAmount()));
        int result = userWalletMapper.updateById(userWallet);
        if (result > 0) {
            if (user.getIsVip() == 0) {
                user.setIsVip(1);
                user.setVipEndTime(LocalDateTime.now().plusMonths(vipPlan.getMonth()));
                baseMapper.updateById(user);
            } else if (user.getIsVip() == 1) {
                user.setVipEndTime(user.getVipEndTime().plusMonths(vipPlan.getMonth()));
                baseMapper.updateById(user);
            }
            UserWalletTransaction userWalletTransaction = new UserWalletTransaction();
            userWalletTransaction.setUserId(userId);
            userWalletTransaction.setTransactionType(2);
            userWalletTransaction.setStatus(2);
            userWalletTransaction.setDirection(2);
            userWalletTransaction.setAmount(vipPlan.getAmount());
            userWalletTransaction.setTitle("开通会员");
            userWalletTransaction.setDescription("余额开通会员: " + vipPlan.getAmount());
            userWalletTransaction.setType(1);
            userWalletTransaction.setBizType(1);
            userWalletTransaction.setBizId(vipId);
            userWalletTransaction.setCreateTime(LocalDateTime.now());
            userWalletTransactionMapper.insert(userWalletTransaction);
            Messages messageInfo = new Messages();
            messageInfo.setUserId(userId);
            messageInfo.setUserName(user.getUserName());
            messageInfo.setTitle("开通会员");
            messageInfo.setContent("您已成功开通会员");
            messageInfo.setType(2);
            messageInfo.setIsRead(0);
            messageInfo.setCreateTime(LocalDateTime.now());
            messageInfo.setDataId(vipPlan.getId());
            messagesMapper.insert(messageInfo);

            return Result.success("开通会员成功！");
        }
        return Result.failed("开通会员失败！");
    }

    @Override
    public Result becomeMember(MemberUserBO memberUserBO) {
        UserEntity user = baseMapper.selectById(memberUserBO.getUserId());
        if (Objects.isNull(user)) {
            return Result.failed("用户不存在，请检查！");
        }
        if (user.getUserType() == 2){
            return Result.failed("商户不能开通会员");
        }
        if (memberUserBO.getOperateType() == null) {
            return Result.failed("请选择操作类型！");
        }
        if (memberUserBO.getOperateType() == 1) {
            if (user.getVipEndTime() != null) {
                if (user.getVipEndTime().isBefore(LocalDateTime.now())) {
                    user.setVipEndTime(LocalDateTime.now().plusDays(memberUserBO.getMemberDays()));
                } else {
                    user.setVipEndTime(user.getVipEndTime().plusDays(memberUserBO.getMemberDays()));
                }
            } else {
                user.setVipEndTime(LocalDateTime.now().plusDays(memberUserBO.getMemberDays()));
            }
            user.setIsVip(1);
            int result = baseMapper.updateById(user);
            if (result <= 0) {
                return Result.failed("开通会员失败！");
            }
        } else {
            user.setIsVip(0);
            int result = baseMapper.updateById(user);
            if (result <= 0) {
                return Result.failed("取消会员失败！");
            }
        }
        String content = memberUserBO.getOperateType() == 1 ? "开通成功" : "取消成功";
        Messages messageInfos = new Messages();
        messageInfos.setUserId(user.getUserId());
        messageInfos.setUserName(user.getUserName());
        messageInfos.setTitle("系统操作会员通知");
        messageInfos.setContent("您的会员：" + content);
        messageInfos.setType(2);
        messageInfos.setIsRead(0);
        messageInfos.setCreateTime(LocalDateTime.now());
        messagesMapper.insert(messageInfos);
        if (user.getMaOpenId() != null) {
            List<String> msgList = new ArrayList<>();
            msgList.add("系统操作会员通知");
            msgList.add("您的会员：" + content);
            SysConfigEntity one = sysConfigDao.queryByKey("wx_send_msg_tz");
            SenInfoCheckUtil.sendMsg(user.getMaOpenId(), one.getParamValue(), msgList, 3);
        }
        if (user.getClientid() != null) {
            pushToSingle("系统操作会员通知", "您的会员：" + content, user.getClientid());
        }
        return Result.success("操作成功！");
    }

    private Result sendMsgTencent(String phone, String state, int code) {
        SmsSingleSenderResult result = null;
        try {
            SysConfigEntity three = sysConfigDao.queryByKey("sms_tencent_client_id");
            String clientId = three.getParamValue();

            SysConfigEntity four = sysConfigDao.queryByKey("sms_tencent_client_secret");
            String clientSecret = four.getParamValue();
            SysConfigEntity name = sysConfigDao.queryByKey("sys_server_name");
            /**
             * 发送短信验证码的状态、
             *
             * 在h5登录环境中 传的状态不是以下三种状态
             */
            SmsSingleSender ssender = new SmsSingleSender(Integer.valueOf(clientId), clientSecret);
//            result = ssender.send(0, "86", phone, "【" + name.getValue() + "】验证码: " + code + "，此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息", "", "");

            switch (state) {
                case "3":
                    result = ssender.send(0, "86", phone, "【" + name.getParamValue() + "】验证码: " + code + "，此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息", "", "");
                    break;
                case "forget":
                    result = ssender.send(0, "86", phone, "【" + name.getParamValue() + "】验证码: " + code + "，您正在执行找回密码操作，10分钟内有效，如非您本人操作，可忽略本条消息", "", "");
                    break;
                case "bind":
                    result = ssender.send(0, "86", phone, "【" + name.getParamValue() + "】验证码: " + code + "，您正在执行绑定手机号操作，10分钟内有效，如非您本人操作，可忽略本条消息", "", "");
                    break;
                case "1":
                    result = ssender.send(0, "86", phone, "【" + name.getParamValue() + "】您有" + code + "未读消息，赶快上线查看吧！", "", "");
                    break;
                case "2":
                    result = ssender.send(0, "86", phone, "【" + name.getParamValue() + "】您的商品已被拍下请尽快安排发货。", "", "");
                    break;
                case "4":
                    result = ssender.send(0, "86", phone, "【" + name.getParamValue() + "】您的订单已取消，请前往查看详情。", "", "");
                    break;
                default:
                    result = ssender.send(0, "86", phone, "【" + name.getParamValue() + "】验证码: " + code + "，此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息", "", "");
                    break;
            }


            System.out.println(result);
            if (result.result == 0) {
                Msg byPhone = msgMapper.findByPhone(phone);
                if (byPhone != null && !(state.equals("1") || state.equals("2") || state.equals("4"))) {
                    byPhone.setCode(String.valueOf(code));
                    byPhone.setPhone(phone);
                    msgMapper.updateById(byPhone);
                } else if (!(state.equals("1") || state.equals("2") || state.equals("4"))) {
                    Msg msg = new Msg();
                    msg.setCode(String.valueOf(code));
                    msg.setPhone(phone);
                    msgMapper.insert(msg);
                }
                UserEntity userByPhone = baseMapper.selectOne(new LambdaQueryWrapper<UserEntity>()
                        .eq(UserEntity::getPhone, phone));
                if (userByPhone != null) {
                    return Result.success("login");
                } else {
                    return Result.success("register");
                }
            } else {
                return Result.failed(6, result.errMsg);
            }
        } catch (HTTPException | JSONException | IOException e) {
            // HTTP 响应码错误
            e.printStackTrace();
        }
        return Result.failed("验证码发送失败");
    }

    private Result sendMsgAlibaba(String phone, String state, int code) {
        //阿里云短信accessKeyId
        SysConfigEntity three = sysConfigDao.queryByKey("sms_ali_access_key");
        String accessKeyId = three.getParamValue();
        //阿里云短信accessSecret
        SysConfigEntity four = sysConfigDao.queryByKey("sms_ali_access_secret");
        String accessSecret = four.getParamValue();
        DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", accessKeyId, accessSecret);
        IAcsClient client = new DefaultAcsClient(profile);
        SysConfigEntity name = sysConfigDao.queryByKey("");
        CommonRequest request = new CommonRequest();
        request.setSysMethod(MethodType.POST);
        request.setSysDomain("dysmsapi.aliyuncs.com");
        request.setSysVersion("2017-05-25");
        request.setSysAction("SendSms");
        request.putQueryParameter("RegionId", "cn-hangzhou");
        request.putQueryParameter("PhoneNumbers", phone);
        request.putQueryParameter("SignName", name.getParamValue());
        String value = "";
        switch (state) {
            case "3":
                value = sysConfigDao.queryByKey("sms_ali_template_login").getParamValue();
                break;
            case "forget":
                value = sysConfigDao.queryByKey("sms_ali_template_forget").getParamValue();
                break;
            case "bind":
                value = sysConfigDao.queryByKey("sms_ali_template_bind").getParamValue();
                break;
            case "dx":
                value = sysConfigDao.queryByKey("sms_ali_template_wd").getParamValue();
                break;
            case "1":
                value = sysConfigDao.queryByKey("sms_ali_template_wd").getParamValue();
                break;
            case "2":
                value = sysConfigDao.queryByKey("sms_ali_template_order").getParamValue();
                break;
            case "4":
                value = sysConfigDao.queryByKey("sms_ali_template_cancel").getParamValue();
                break;
            default:
                value = sysConfigDao.queryByKey("sms_ali_template_login").getParamValue();
                break;
        }
//        String value = commonInfoService.findOne(80).getValue();
        request.putQueryParameter("TemplateCode", value);
        request.putQueryParameter("TemplateParam", "{\"code\":\"" + code + "\"}");
        try {
            CommonResponse response = client.getCommonResponse(request);
            System.out.println(response.getData());
            String data = response.getData();
            JSONObject jsonObject = JSON.parseObject(data);
            if ("OK".equals(jsonObject.get("Code"))) {
                Msg byPhone = msgMapper.findByPhone(phone);
                if (byPhone != null) {
                    byPhone.setCode(String.valueOf(code));
                    byPhone.setPhone(phone);
                    msgMapper.updateById(byPhone);
                } else {
                    Msg msg = new Msg();
                    msg.setCode(String.valueOf(code));
                    msg.setPhone(phone);
                    msgMapper.insert(msg);
                }
                return Result.success("login");
            } else {
                if (jsonObject.get("Message").toString().contains("分钟")) {
                    return Result.failed("短信发送过于频繁，请一分钟后再试！");
                } else if (jsonObject.get("Message").toString().contains("小时")) {
                    return Result.failed("短信发送过于频繁，请一小时后再试！");
                } else if (jsonObject.get("Message").toString().contains("天")) {
                    return Result.failed("短信发送过于频繁，请明天再试！");
                }
                log.info(jsonObject.get("Message").toString());
                return Result.failed("短信发送失败！");
            }
        } catch (ClientException | com.aliyuncs.exceptions.ClientException e) {
            e.printStackTrace();
        }
        return Result.failed("验证码发送失败");
    }

    private Result sendMsgDXB(String phone, String state, int code) {
        SysConfigEntity three = sysConfigDao.queryByKey("sms_smsbao_username");
        SysConfigEntity four = sysConfigDao.queryByKey("sms_smsbao_password");
        SysConfigEntity name = sysConfigDao.queryByKey("sys_server_name");
        String testUsername = three.getParamValue(); //在短信宝注册的用户名
        String testPassword = four.getParamValue(); //在短信宝注册的密码
//        String value = "【" + name.getValue() + "】验证码: " + code + "，此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息";
        String value = "";
        switch (state) {
            case "3":
                value = "【" + name.getParamValue() + "】验证码: " + code + "，此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息";
                break;
            case "forget":
                value = "【" + name.getParamValue() + "】验证码: " + code + "，您正在执行找回密码操作，10分钟内有效，如非您本人操作，可忽略本条消息";
                break;
            case "bind":
                value = "【" + name.getParamValue() + "】验证码: " + code + "，您正在执行绑定手机号操作，10分钟内有效，如非您本人操作，可忽略本条消息";
                break;
            case "dx":
                value = "【" + name.getParamValue() + "】您有" + code + "条未读消息，赶快上线查看吧！";
                break;
            case "1":
                value = "【" + name.getParamValue() + "】您有" + code + "条未读消息，赶快上线查看吧！";
                break;
            case "2":
                value = "【" + name.getParamValue() + "】您的商品已被拍下请尽快安排发货。";
                break;
            case "4":
                value = "【" + name.getParamValue() + "】您的订单已取消，请前往查看详情。";
                break;
            default:
                value = "【" + name.getParamValue() + "】验证码: " + code + "，此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息";
                break;
        }
        StringBuilder httpArg = new StringBuilder();
        httpArg.append("u=").append(testUsername).append("&");
        httpArg.append("p=").append(Md5Utils.md5s(testPassword)).append("&");
        httpArg.append("m=").append(phone).append("&");
        httpArg.append("c=").append(Md5Utils.encodeUrlString(value, "UTF-8"));
        String result = Md5Utils.request("https://api.smsbao.com/sms", httpArg.toString());
        log.error("短信包返回值：" + result);
        if ("0".equals(result)) {
            Msg byPhone = msgMapper.findByPhone(phone);
            if (byPhone != null && !(state.equals("1") || state.equals("2") || state.equals("4"))) {
                byPhone.setCode(String.valueOf(code));
                byPhone.setPhone(phone);
                msgMapper.updateById(byPhone);
            } else if (!(state.equals("1") || state.equals("2") || state.equals("4"))) {
                Msg msg = new Msg();
                msg.setCode(String.valueOf(code));
                msg.setPhone(phone);
                msgMapper.insert(msg);
            }
            UserEntity userByPhone = baseMapper.selectOne(new LambdaQueryWrapper<UserEntity>()
                    .eq(UserEntity::getPhone, phone));
            if (userByPhone != null) {
                return Result.success("login");
            } else {
                return Result.success("register");
            }
        } else {
//            return ResultUtil.error(6, result.errMsg);
            if ("30".equals(result)) {
                return Result.failed("错误密码");
            } else if ("40".equals(result)) {
                return Result.failed("账号不存在");
            } else if ("41".equals(result)) {
                return Result.failed("余额不足");
            } else if ("43".equals(result)) {
                return Result.failed("IP地址限制");
            } else if ("50".equals(result)) {
                return Result.failed("内容含有敏感词");
            } else if ("51".equals(result)) {
                return Result.failed("手机号码不正确");
            }
        }

        return Result.failed("验证码发送失败");
    }

    @Override
    public HashMap<String, Object> getExtensionData(Long userId) {

        UserEntity userEntity = baseMapper.selectById(userId);
        HashMap<String, Object> map = new HashMap<>();
        Long countChildren = baseMapper.selectCount(new QueryWrapper<UserEntity>().eq("superior_invitation_code", userEntity.getInvitationCode()));
        Long countChildrenChildren = baseMapper.selectCount(new QueryWrapper<UserEntity>().eq("inviter_inviter_code", userEntity.getInvitationCode()));
        BigDecimal oneMoney = detailsService.getOneProfit(userId, 1);
        BigDecimal twoMoney = detailsService.getOneProfit(userId, 2);
        map.put("countChildren", countChildren == null ? 0 : countChildren);
        map.put("countChildrenChildren", countChildrenChildren == null ? 0 : countChildrenChildren);
        map.put("extensionProfit", oneMoney.add(twoMoney));
        map.put("oneMoney", oneMoney);
        map.put("twoMoney", twoMoney);
        return map;


    }

    @Override
    public IPage<HashMap<String, Object>> getUserIncomeList(Long userId, Integer type, Integer page, Integer limit) {

        Page<HashMap<String, Object>> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>(1,500);
        }
        UserEntity userEntity = baseMapper.selectById(userId);
        return baseMapper.getUserIncomeList(pages, type, userEntity.getInvitationCode(), userEntity.getUserId());
    }
    @Override
    public IPage<UserEntity> getExtensionList(Long userId, Integer type, Integer page, Integer limit) {
        Page<UserEntity> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>(1,500);
        }
        UserEntity loginEntity = baseMapper.selectOne(new QueryWrapper<UserEntity>().eq("user_id", userId));
        if (loginEntity != null) {
            QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
            if (type == 1) {
                queryWrapper.eq("superior_invitation_code", loginEntity.getInvitationCode());
//                return userService.page(pages, new QueryWrapper<UserEntity>().eq("inviter_code", loginEntity.getInvitationCode()));
            } else if (type == 2) {
                queryWrapper.eq("inviter_inviter_code", loginEntity.getInvitationCode());
//                return userService.page(pages, new QueryWrapper<UserEntity>().eq("inviter_inviter_code", loginEntity.getInvitationCode()));
            } else {
                // 如果type为null，返回一级和二级团队成员
                queryWrapper.or().eq("superior_invitation_code", loginEntity.getInvitationCode())
                        .or().eq("inviter_inviter_code", loginEntity.getInvitationCode());
//                return null;
            }
            IPage<UserEntity> userEntityIPage = baseMapper.selectPage(pages, queryWrapper);
            return userEntityIPage;
        } else {
            return null;
        }
    }


    @Override
    public IPage<UserEntity> getAuthExtensionList(Long userId, Integer page, Integer limit) {

        Page<UserEntity> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>(1,500);
        }
        UserEntity loginEntity = baseMapper.selectOne(new QueryWrapper<UserEntity>().eq("user_id", userId));
        return baseMapper.getAuthExtensionList(pages,loginEntity.getInvitationCode());
    }

    @Override
    public IPage<HashMap<String, Object>> getProfitList(Long userId, Integer type, Integer page, Integer limit) {

        Page<HashMap<String, Object>> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>(1,500);
        }
        return detailsMapper.getProfitList(pages, userId, type);


    }


}
