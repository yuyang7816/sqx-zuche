package com.sqx.app.information.color.domain.vo;

import com.sqx.app.information.color.domain.CarColor;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/12
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ColorInfoVo extends CarColor {

    /**
     * 语言名称
     */
    private String languageName;
}
