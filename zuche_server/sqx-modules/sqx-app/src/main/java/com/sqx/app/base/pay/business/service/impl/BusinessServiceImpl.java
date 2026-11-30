package com.sqx.app.base.pay.business.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.sqx.app.base.pay.business.service.BusinessService;
import com.sqx.app.base.pay.domain.BusinessParam;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2025/4/21
 */
@Slf4j
@Service
public class BusinessServiceImpl implements BusinessService {

    @Resource
    private PayDetailsMapper payDetailsMapper;

    @Override
    public void process(BusinessParam param) {
        // 业务处理
        if (param.getOrderNo() != null){
            PayDetails payDetails = payDetailsMapper.selectOne(new LambdaQueryWrapper<PayDetails>()
                    .eq(PayDetails::getOrderNo, param.getOrderNo()));
            if (payDetails != null){
                payDetails.setAmount(param.getAmount());

            }
        }
        log.info("支付业务处理");

    }
}
