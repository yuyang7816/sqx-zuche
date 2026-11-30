package com.sqx.common.pay.channel.wechat.service;

import com.sqx.common.pay.channel.wechat.domain.WxPayConfig;
import com.sqx.common.redis.utils.ConfigUtil;
import org.springframework.stereotype.Service;

/**
 * @author chengming
 * @since 2026/1/9
 */
@Service
public class WxPayConfigService {

    public WxPayConfig getWxPayConfig() {
        String appId = ConfigUtil.getConfigValueOrDefault("pay_wx_app_id");
        String jsapiAppId = ConfigUtil.getConfigValueOrDefault("pay_wx_jsapi_app_id");
        String h5AppId = ConfigUtil.getConfigValueOrDefault("pay_wx_h5_app_id");
        String mchId = ConfigUtil.getConfigValue("pay_wechat_mch_id");
        String mchKey = ConfigUtil.getConfigValue("pay_wechat_mch_key");
        String keyPath = ConfigUtil.getConfigValue("pay_wx_key_path");

        WxPayConfig wxPayConfig = new WxPayConfig();
        wxPayConfig.setAppId(appId);
        wxPayConfig.setJsAppId(jsapiAppId);
        wxPayConfig.setH5AppId(h5AppId);
        wxPayConfig.setMchId(mchId);
        wxPayConfig.setMchKey(mchKey);
        wxPayConfig.setKeyPath(keyPath);
        return wxPayConfig;
    }
}
