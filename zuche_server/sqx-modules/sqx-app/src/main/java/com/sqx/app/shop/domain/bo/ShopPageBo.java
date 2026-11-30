package com.sqx.app.shop.domain.bo;

import com.sqx.common.mybatis.domain.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2024/9/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ShopPageBo extends PageParam {

    /**
     * 商户名称
     */
    @Schema(description = "商户名称")
    private String shopName;

    /**
     * 法人名称
     */
    @Schema(description = "法人名称")
    private String userName;

    /**
     * 商户状态 1待审核 2正常 3已拒绝 4禁用
     */
    @Schema(description = "商户状态 1待审核 2正常 3已拒绝 4禁用")
    private Integer status;

    /**
     * 城市
     */
    @Schema(description = "城市")
    private String city;
}
