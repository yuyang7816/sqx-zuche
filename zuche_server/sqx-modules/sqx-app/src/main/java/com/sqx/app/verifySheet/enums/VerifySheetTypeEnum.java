package com.sqx.app.verifySheet.enums;

/**
 * @author chengming
 * @since 2024/9/20
 */
public enum VerifySheetTypeEnum {
    /**
     * 验车单类型 1取车验车单 2还车验车单
     */
    TAKE(1, "取车验车单"),
    BACK(2, "还车验车单")
    ;

    private final Integer code;
    private final String desc;

    VerifySheetTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer code() {
        return code;
    }

    public String desc() {
        return desc;
    }
}
