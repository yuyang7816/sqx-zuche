package com.sqx.app.base.auth.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.sqx.app.base.auth.domain.bo.*;
import com.sqx.app.base.auth.domain.vo.LoginVO;
import com.sqx.app.base.auth.domain.vo.WxLoginVo;
import com.sqx.app.base.auth.service.AppAuthService;
import com.sqx.app.base.constants.SysConfigConstant;
import com.sqx.app.base.enums.AppError;
import com.sqx.app.base.enums.ClientEnum;
import com.sqx.app.base.user.db.service.IUserService;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.enums.UserStatus;
import com.sqx.app.base.user.enums.UserType;
import com.sqx.app.base.utils.RequestUtil;
import com.sqx.app.base.utils.SysConfigUtil;
import com.sqx.app.base.utils.wx.WxJsLoginRes;
import com.sqx.app.base.utils.wx.WxMpOAuthRes;
import com.sqx.app.base.utils.wx.WxUserPhone;
import com.sqx.app.base.utils.wx.WxUtil;
import com.sqx.app.base.verifyCode.service.VerifyCodeService;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.utils.GenUtil;
import com.sqx.common.core.utils.Md5Utils;
import com.sqx.common.shiro.utils.JwtUtil;
import com.sqx.system.db.mapper.SysConfigDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * @author chengming
 * @since 2025/4/22
 */
@Service
public class AppAuthServiceImpl implements AppAuthService {

    @Autowired
    private IUserService iUserService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private VerifyCodeService verifyCodeService;
    @Autowired
    private WxUtil wxUtil;
    @Resource
    private UserWalletMapper userWalletMapper;

    @Resource
    private SysConfigDao sysConfigDao;

    @Override
    public Result<LoginVO> phonePasswordLogin(PhonePasswordLoginBO phonePasswordLoginBO) {
        UserEntity userEntity = getUserByPhone(phonePasswordLoginBO.getPhoneNo());
        if (Objects.isNull(userEntity)) {
            throw new BizException(AppError.PHONE_NOT_REGISTER);
        }

        if (1 != userEntity.getStatus()) {
            throw new BizException(AppError.ACCOUNT_ABNORMAL);
        }

        String encryptPassword = Md5Utils.md5s(phonePasswordLoginBO.getPassword());

        if (!Objects.equals(encryptPassword, userEntity.getPassword())) {
            throw new BizException(AppError.PHONE_OR_PASSWORD_ERROR);
        }

        bindMpOpenIdIfPresent(userEntity, phonePasswordLoginBO.getMpOpenId());

        LoginVO vo = buildLoginResult(userEntity);
        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> phoneCodeLogin(PhoneCodeLoginBO phoneCodeLoginBO) {
        // 校验验证码
        if (!verifyCodeService.verify(phoneCodeLoginBO.getPhoneNo(), phoneCodeLoginBO.getVerifyCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        UserEntity userEntity = getUserByPhone(phoneCodeLoginBO.getPhoneNo());
        if (Objects.isNull(userEntity)) {
            String superiorInvitationCode = sysConfigDao.queryByKey("sys_invite_code").getParamValue();
            // 注册流程
            UserEntity userInfo = registerPhone(phoneCodeLoginBO.getPhoneNo(), null, null, null, null,
                    superiorInvitationCode);
            LoginVO vo = buildLoginResult(userInfo);
            return Result.success(vo);
        }

        if (1 != userEntity.getStatus()) {
            throw new BizException(AppError.ACCOUNT_ABNORMAL);
        }

        LoginVO vo = buildLoginResult(userEntity);
        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> phoneRegister(PhoneRegisterBO phoneRegisterBO) {
        if (!verifyCodeService.verify(phoneRegisterBO.getPhoneNo(), phoneRegisterBO.getCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        UserEntity userInfo = registerPhone(phoneRegisterBO.getPhoneNo(), phoneRegisterBO.getPassword(),
                phoneRegisterBO.getUsername(), phoneRegisterBO.getSysPhone(), phoneRegisterBO.getPlatform(),
                phoneRegisterBO.getSuperiorInvitationCode());
        if (StringUtils.isNotBlank( phoneRegisterBO.getSuperiorInvitationCode())) {
            UserEntity superior = iUserService.getOne(new QueryWrapper<UserEntity>()
                    .eq("invitation_code",  phoneRegisterBO.getSuperiorInvitationCode()));
            if (superior != null) {
                userInfo.setSuperiorInvitationCode( phoneRegisterBO.getSuperiorInvitationCode());
                //判断邀请员是否有上级
                if (StringUtils.isNotBlank(superior.getSuperiorInvitationCode())) {
                    UserEntity inviter = iUserService.getOne(new QueryWrapper<UserEntity>()
                            .eq("invitation_code", superior.getSuperiorInvitationCode()));
                    if (inviter != null){
                        userInfo.setInviterInviterCode(inviter.getInvitationCode());
                    }
                }
            }
        }

        LoginVO vo = buildLoginResult(userInfo);
        return Result.success(vo);
    }

    @Override
    public Result<Void> resetPassword(ResetPasswordBO resetPasswordBO) {
        if (!verifyCodeService.verify(resetPasswordBO.getPhone(), resetPasswordBO.getCode())) {
            throw new BizException(AppError.VERIFY_CODE_ERROR);
        }

        if (!checkPhoneExist(resetPasswordBO.getPhone())) {
            throw new BizException(AppError.PHONE_NOT_REGISTER);
        }

        UpdateWrapper<UserEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda()
                .eq(UserEntity::getPhone, resetPasswordBO.getPhone())
                .set(UserEntity::getPassword, Md5Utils.md5s(resetPasswordBO.getPassword()));

        iUserService.update(new UserEntity(), updateWrapper);

        return Result.success();
    }

    private boolean checkPhoneExist(String phone) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserEntity::getPhone, phone);
        return iUserService.exists(queryWrapper);
    }

    /**
     * 手机号注册
     *
     * @param phoneNo
     * @param sysPhone
     * @param platform
     * @param superiorInvitationCode
     * @return
     */
    private UserEntity registerPhone(String phoneNo, String password, String username, Integer sysPhone, String platform, String superiorInvitationCode) {
        UserEntity userEntity = getUserByPhone(phoneNo);
        if (Objects.nonNull(userEntity)) {
            throw new BizException(AppError.PHONE_REGISTERED);
        }

        UserEntity userInfo = new UserEntity();
        userInfo.setUserName(StringUtils.isNotBlank(username) ? username : phoneNo);
        userInfo.setPhone(phoneNo);
        userInfo.setSysPhone(sysPhone);
        userInfo.setStatus(UserStatus.ENABLE.getCode());
        userInfo.setPlatform(platform);
        userInfo.setUserType(UserType.USER.getCode());
        userInfo.setIsVip(0);
        userInfo.setInvitationCode(GenUtil.genInviteCode(phoneNo));
        userInfo.setDivideScale(sysConfigDao.queryByKey("one_commission").getParamValue());
        userInfo.setDivideTwoScale(sysConfigDao.queryByKey("two_commission").getParamValue());
        if (StringUtils.isNotBlank(superiorInvitationCode)) {
            UserEntity superior = iUserService.getOne(new QueryWrapper<UserEntity>()
                    .eq("invitation_code", superiorInvitationCode));
            if (superior != null) {
                userInfo.setSuperiorInvitationCode(superiorInvitationCode);
                //判断邀请员是否有上级
                if (StringUtils.isNotBlank(superior.getSuperiorInvitationCode())) {
                    UserEntity inviter = iUserService.getOne(new QueryWrapper<UserEntity>()
                            .eq("invitation_code", superior.getSuperiorInvitationCode()));
                    if (inviter != null){
                        userInfo.setInviterInviterCode(inviter.getInvitationCode());
                    }
                }
            }
        }

        if (StringUtils.isNotBlank(password)) {
            String encryptPassword = Md5Utils.md5s(password);
            userInfo.setPassword(encryptPassword);
        }

        iUserService.save(userInfo);
        UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userInfo.getUserId()));
        if (userWallet == null) {
            userWallet = new UserWallet();
            userWallet.setUserId(userInfo.getUserId());
            userWallet.setAmount(BigDecimal.ZERO);
            userWallet.setShopAmount(BigDecimal.ZERO);
            userWallet.setCreateTime(LocalDateTime.now());
            userWalletMapper.insert(userWallet);
        }

        /* 其他业务 */

        return userInfo;
    }

    @Override
    public Result<WxLoginVo> wxLogin(String code) {
        String appId = SysConfigUtil.getConfigValue("sys_wechat_jsapi_appid");
        String secret = SysConfigUtil.getConfigValue("sys_wechat_jsapi_secret");

        WxJsLoginRes wxJsLoginRes = wxUtil.wxJsLogin(appId, secret, code);

        WxLoginVo vo = new WxLoginVo();
        vo.setSessionKey(wxJsLoginRes.getSessionKey());
        vo.setUnionid(wxJsLoginRes.getUnionid());
        vo.setErrmsg(wxJsLoginRes.getErrmsg());
        vo.setOpenid(wxJsLoginRes.getOpenid());
        vo.setErrmsg(wxJsLoginRes.getErrmsg());

        // 是否绑定手机号
        UserEntity userEntity = iUserService.getByOpenId(wxJsLoginRes.getOpenid());
        if (Objects.isNull(userEntity) || StringUtils.isBlank(userEntity.getPhone())) {
            vo.setBindPhone(false);
        } else {
            LoginVO loginVO = buildLoginResult(userEntity);
            vo.setLoginVO(loginVO);
            vo.setUserEntity(userEntity);
            vo.setBindPhone(true);
        }

        return Result.success(vo);
    }

    @Override
    public Result<LoginVO> wxJsRegister(WxJsRegisterBo wxJsRegisterBo) {
        boolean mpClient = isMpOpenIdType(wxJsRegisterBo.getOpenIdType());
        UserEntity userEntity = mpClient
                ? iUserService.getByMpOpenId(wxJsRegisterBo.getOpenId())
                : iUserService.getByOpenId(wxJsRegisterBo.getOpenId());
        if (Objects.nonNull(userEntity)) {
            if (StringUtils.isBlank(userEntity.getPhone())) {
                userEntity.setPhone(wxJsRegisterBo.getPhone());
                iUserService.updateById(userEntity);
            } else {
                bindOpenIdToUser(userEntity, wxJsRegisterBo.getOpenId(), mpClient);
            }

            // 已注册过, 直接登录
            LoginVO vo = buildLoginResult(userEntity);
            return Result.success(vo);
        }

        UserEntity userByPhone = getUserByPhone(wxJsRegisterBo.getPhone());
        if (Objects.nonNull(userByPhone)) {
            bindOpenIdToUser(userByPhone, wxJsRegisterBo.getOpenId(), mpClient);

            // 已注册过, 直接登录
            LoginVO vo = buildLoginResult(userByPhone);
            return Result.success(vo);
        }

        UserEntity userInfo = new UserEntity();
        userInfo.setUserName(wxJsRegisterBo.getUsername());
        userInfo.setAvatar(wxJsRegisterBo.getAvatar());
        userInfo.setPhone(wxJsRegisterBo.getPhone());
        userInfo.setStatus(UserStatus.ENABLE.getCode());
        userInfo.setPlatform(mpClient ? "MP" : "JS");
        userInfo.setUserType(UserType.USER.getCode());
        userInfo.setIsVip(0);
        userInfo.setInvitationCode(GenUtil.genInviteCode(wxJsRegisterBo.getPhone()));
        if (mpClient) {
            userInfo.setMpOpenId(wxJsRegisterBo.getOpenId());
        } else {
            userInfo.setMaOpenId(wxJsRegisterBo.getOpenId());
        }
        userInfo.setCreateTime(LocalDateTime.now());
        userInfo.setDivideScale(sysConfigDao.queryByKey("one_commission").getParamValue());
        userInfo.setDivideTwoScale(sysConfigDao.queryByKey("two_commission").getParamValue());
        if (StringUtils.isNotBlank(wxJsRegisterBo.getSuperiorInvitationCode())) {
            UserEntity superior = iUserService.getOne(new QueryWrapper<UserEntity>()
                    .eq("invitation_code", wxJsRegisterBo.getSuperiorInvitationCode()));
            if (superior != null) {
                userInfo.setSuperiorInvitationCode(wxJsRegisterBo.getSuperiorInvitationCode());
                //判断邀请员是否有上级
                if (StringUtils.isNotBlank(superior.getSuperiorInvitationCode())) {
                    UserEntity inviter = iUserService.getOne(new QueryWrapper<UserEntity>()
                            .eq("invitation_code", superior.getSuperiorInvitationCode()));
                    if (inviter != null){
                        userInfo.setInviterInviterCode(inviter.getInvitationCode());
                    }
                }
            } else {
                return Result.failed("邀请码不存在");
            }
        }
        iUserService.save(userInfo);
        UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userInfo.getUserId()));
        if (userWallet == null) {
            userWallet = new UserWallet();
            userWallet.setUserId(userInfo.getUserId());
            userWallet.setAmount(BigDecimal.ZERO);
            userWallet.setShopAmount(BigDecimal.ZERO);
            userWallet.setCreateTime(LocalDateTime.now());
            userWalletMapper.insert(userWallet);
        }

        /* 其他业务 */

        LoginVO vo = buildLoginResult(userInfo);
        return Result.success(vo);
    }

    @Override
    public Result<Object> decryptPhone(DecryptPhoneBo decryptPhoneBo) {
        String decryptS5 = wxUtil.decryptS5(decryptPhoneBo.getDecryptData(), decryptPhoneBo.getKey(), decryptPhoneBo.getIv());
        return Result.success(JSONObject.parseObject(decryptS5));
    }

    @Override
    public WxUserPhone getWxUserPhoneNumber(String code, String openId) {
        WxUserPhone wxUserPhone = wxUtil.getUserPhoneNumber(code, openId, RequestUtil.getClientType());

        return wxUserPhone;
    }

    @Override
    public Result<WxLoginVo> wxMpLogin(String code) {
        if (!SysConfigUtil.isMpLoginOpen()) {
            throw new BizException("微信公众号登录未开启");
        }
        String appId = SysConfigUtil.getConfigValue(SysConfigConstant.SYS.SYS_WECHAT_H5_APPID);
        String secret = SysConfigUtil.getConfigValue(SysConfigConstant.SYS.SYS_WECHAT_H5_SECRET);
        if (StringUtils.isBlank(appId) || StringUtils.isBlank(secret)) {
            throw new BizException("微信公众号未配置，请联系管理员");
        }

        WxMpOAuthRes oauthRes = wxUtil.wxMpOAuthAccessToken(appId, secret, code);

        WxLoginVo vo = new WxLoginVo();
        vo.setOpenid(oauthRes.getOpenid());
        vo.setUnionid(oauthRes.getUnionid());

        UserEntity userEntity = iUserService.getByMpOpenId(oauthRes.getOpenid());
        if (Objects.isNull(userEntity) || StringUtils.isBlank(userEntity.getPhone())) {
            vo.setBindPhone(false);
        } else {
            LoginVO loginVO = buildLoginResult(userEntity);
            vo.setLoginVO(loginVO);
            vo.setUserEntity(userEntity);
            vo.setBindPhone(true);
        }

        return Result.success(vo);
    }

    @Override
    public Result<Void> bindMpOpenId(Long userId, String mpOpenId) {
        if (userId == null || StringUtils.isBlank(mpOpenId)) {
            throw new BizException("参数错误");
        }
        UserEntity userEntity = iUserService.getById(userId);
        if (userEntity == null) {
            throw new BizException(AppError.ACCOUNT_ABNORMAL);
        }
        bindMpOpenIdIfPresent(userEntity, mpOpenId);
        return Result.success();
    }

    private boolean isMpOpenIdType(String openIdType) {
        return StringUtils.equalsIgnoreCase(openIdType, "mp");
    }

    private void bindOpenIdToUser(UserEntity userEntity, String openId, boolean mpClient) {
        if (mpClient) {
            bindMpOpenIdIfPresent(userEntity, openId);
        } else if (StringUtils.isBlank(userEntity.getMaOpenId())) {
            userEntity.setMaOpenId(openId);
            iUserService.updateById(userEntity);
        }
    }

    private void bindMpOpenIdIfPresent(UserEntity userEntity, String mpOpenId) {
        if (userEntity == null || StringUtils.isBlank(mpOpenId)) {
            return;
        }
        if (StringUtils.isNotBlank(userEntity.getMpOpenId())
                && !StringUtils.equals(userEntity.getMpOpenId(), mpOpenId)) {
            return;
        }
        if (StringUtils.isBlank(userEntity.getMpOpenId())) {
            userEntity.setMpOpenId(mpOpenId);
            iUserService.updateById(userEntity);
        }
    }

    /**
     * 构建登录返回值
     *
     * @param userEntity 用户信息
     * @return
     */
    private LoginVO buildLoginResult(UserEntity userEntity) {
        LoginVO vo = new LoginVO();

        //生成token
        String token = jwtUtil.generateToken(userEntity.getUserId());
        vo.setToken(token);
        vo.setExpire(jwtUtil.getExpire());
        vo.setUser(userEntity);
        return vo;

    }

    /**
     * 手机号获取用户信息
     *
     * @param phoneNo 手机号
     * @return
     */
    private UserEntity getUserByPhone(String phoneNo) {
        QueryWrapper<UserEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserEntity::getPhone, phoneNo);

        return iUserService.getOne(queryWrapper);
    }
}
