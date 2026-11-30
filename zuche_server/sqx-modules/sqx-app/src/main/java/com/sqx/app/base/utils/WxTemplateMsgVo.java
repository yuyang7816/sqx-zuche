package com.sqx.app.base.utils;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/11/15 10:52
 */
@Data
public class WxTemplateMsgVo implements Serializable {

    private String touser;

    private String template_id;

    private String url;

    private Map<String, TemplateParam> data;

}
