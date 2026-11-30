package com.sqx.app.base.user.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2026/1/21
 */
@Data
public class HistoryBO extends PageParam {

    @Schema(description = "用户ID")
    private Long userId;
}
