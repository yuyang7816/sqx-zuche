package com.sqx.app.base.user.domain.vo;

import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/10/20
 */
@Data
public class UserVo extends UserEntity {

    @Schema(description = "是否认证")
    private Boolean isAuthentication;

    @Schema(description = "用户钱包")
    private BigDecimal wallet;
}
