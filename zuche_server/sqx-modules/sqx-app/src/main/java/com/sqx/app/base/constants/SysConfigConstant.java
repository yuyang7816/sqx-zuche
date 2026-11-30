package com.sqx.app.base.constants;

/**
 * @author chengming
 * @since 2025/12/19
 */
public interface SysConfigConstant {

    /**
     * 系统配置
     */
    interface SYS {
        /**
         * 用户端小程序appid
         */
        String SYS_USER_MA_APPID = "sys_wechat_jsapi_appid";

        /**
         * 用户端小程序secret
         */
        String SYS_USER_MA_SECRET = "sys_wechat_jsapi_secret";

        /**
         * 微信公众号（H5）appid
         */
        String SYS_WECHAT_H5_APPID = "sys_wechat_h5_appid";

        /**
         * 微信公众号（H5）secret
         */
        String SYS_WECHAT_H5_SECRET = "sys_wechat_h5_secret";

        /**
         * 是否开启微信公众号登录（H5 微信内置浏览器），默认否
         */
        String SYS_WECHAT_MP_LOGIN_OPEN = "sys_wechat_mp_login_open";

        /**
         * h5服务域名配置
         */
        String SYS_H5_DOMAIN = "sys_h5_domain";
    }
}
