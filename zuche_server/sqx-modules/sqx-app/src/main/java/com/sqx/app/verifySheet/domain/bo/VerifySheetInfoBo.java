package com.sqx.app.verifySheet.domain.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Data
public class VerifySheetInfoBo {

    /**
     * 验车单id
     */
    @Schema(description = "验车单id")
    private Long verifySheetId;
}
