package com.sqx.app.payDetails.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.app.payDetails.domain.bo.PayDetailsPageBo;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.domain.vo.PayDetailsVo;

/**
 * 用户支付详情 服务类
 *
 * @author sqx
 * @since 2025-02-19 15:47:10
 */
public interface PayDetailsService extends IService<PayDetails> {
    PayDetails getByOrderNo(String outTradeNo);

    IPage<PayDetailsVo> pageInfo(PayDetailsPageBo payDetailsPageBo);
}
