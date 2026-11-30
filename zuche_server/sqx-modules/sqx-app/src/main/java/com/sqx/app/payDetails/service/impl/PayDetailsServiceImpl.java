package com.sqx.app.payDetails.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.payDetails.domain.bo.PayDetailsPageBo;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.domain.vo.PayDetailsVo;
import com.sqx.app.payDetails.mapper.PayDetailsMapper;
import com.sqx.app.payDetails.service.PayDetailsService;
import com.sqx.common.mybatis.utils.PageUtil;
import org.springframework.stereotype.Service;

/**
 * 用户支付详情 服务实现类
 *
 * @author sqx
 * @since 2025-02-19 15:47:10
 */
@Service
public class PayDetailsServiceImpl extends ServiceImpl<PayDetailsMapper, PayDetails> implements PayDetailsService {

    @Override
    public PayDetails getByOrderNo(String outTradeNo) {
        return this.getOne(new LambdaQueryWrapper<PayDetails>().eq(PayDetails::getOrderNo, outTradeNo));
    }

    @Override
    public IPage<PayDetailsVo> pageInfo(PayDetailsPageBo payDetailsPageBo) {
        Page<PayDetails> initPage = PageUtil.initPage(payDetailsPageBo.getPage(), payDetailsPageBo.getLimit());
        return this.baseMapper.pageInfo(initPage, payDetailsPageBo);
    }
}
