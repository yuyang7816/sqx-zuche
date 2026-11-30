package com.sqx.app.verifySheet.domain.vo;

import com.sqx.app.verifySheet.domain.CarVerifySheet;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author chengming
 * @since 2024/9/20
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class VerifySheetInfoVo extends CarVerifySheet {

    /**
     * 车辆详情图
     */
    @Schema(description = "车辆详情图")
    private List<String> carInfoImgList;

    /**
     * 验车图列表
     */
    @Schema(description = "验车图列表")
    private List<String> verifyImgList;
}
