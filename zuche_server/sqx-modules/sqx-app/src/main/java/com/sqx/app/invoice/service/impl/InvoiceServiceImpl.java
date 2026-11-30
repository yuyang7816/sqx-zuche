package com.sqx.app.invoice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.information.brand.db.mapper.CarBrandMapper;
import com.sqx.app.information.info.mapper.CarInformationMapper;
import com.sqx.app.information.model.db.mapper.CarModelMapper;
import com.sqx.app.invoice.domain.bo.InvoiceInfoBo;
import com.sqx.app.invoice.domain.bo.InvoicePageBo;
import com.sqx.app.invoice.domain.bo.InvoiceSaveBo;
import com.sqx.app.invoice.domain.bo.InvoiceUpdateBo;
import com.sqx.app.invoice.domain.entity.Invoice;
import com.sqx.app.invoice.domain.vo.InvoiceInfoVo;
import com.sqx.app.invoice.domain.vo.InvoiceVo;
import com.sqx.app.invoice.mapper.InvoiceMapper;
import com.sqx.app.invoice.service.InvoiceService;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 发票 服务实现类
 *
 * @author sqx
 * @since 2025-02-21 14:13:26
 */
@Service
public class InvoiceServiceImpl extends ServiceImpl<InvoiceMapper, Invoice> implements InvoiceService {

    @Resource
    private CarOrderMapper carOrderMapper;

    @Override
    public Result<Void> saveInfo(InvoiceSaveBo invoiceSaveBo) {
        if (Objects.nonNull(invoiceSaveBo.getOrderIds())) {
            String[] split = invoiceSaveBo.getOrderIds().trim().split(",");
            for (String orderId : split) {
                carOrderMapper.update(new CarOrder(), new LambdaUpdateWrapper<CarOrder>()
                        .eq(CarOrder::getId, orderId)
                        .set(CarOrder::getIsInvoice, 2));
                long count = baseMapper.selectCount(new LambdaQueryWrapper<Invoice>()
                        .eq(Invoice::getOrderId, orderId));
                if (count > 0) {
                    log.error("订单" + orderId + "您已经申请开具发票，请勿重复提交！");
                    continue;
                }
                Invoice invoice = new Invoice();
                BeanUtils.copyProperties(invoiceSaveBo, invoice);
                invoice.setStatus(1);
                invoice.setOrderId(Long.valueOf(orderId));
                this.save(invoice);
            }
        }
        return Result.success();
    }

    @Override
    public Result<IPage<InvoiceVo>> pageInfo(InvoicePageBo invoicePageBo) {
//        Page<Invoice> initPage = PageUtil.initPage(invoicePageBo.getPage(), invoicePageBo.getLimit());
//
//        QueryWrapper<Invoice> queryWrapper = new QueryWrapper<>();
//        queryWrapper.lambda()
//                .eq(Objects.nonNull(invoicePageBo.getUserId()), Invoice::getUserId, invoicePageBo.getUserId())
//                .like(StringUtils.isNotBlank(invoicePageBo.getTitle()), Invoice::getTitle, invoicePageBo.getTitle())
//                .like(StringUtils.isNotBlank(invoicePageBo.getUserName()), Invoice::getUserName, invoicePageBo.getUserName())
//                .eq(Objects.nonNull(invoicePageBo.getType()), Invoice::getType, invoicePageBo.getType())
//                .eq(Objects.nonNull(invoicePageBo.getStatus()), Invoice::getStatus, invoicePageBo.getStatus())
//                .orderByDesc(Invoice::getCreateTime);
//
//        IPage<Invoice> iPage = this.page(initPage, queryWrapper);
//        List<InvoiceVo> voList = new ArrayList<>();
//        if (CollectionUtils.isNotEmpty(iPage.getRecords())) {
//            for (Invoice record : iPage.getRecords()) {
//                InvoiceVo vo = new InvoiceVo();
//                BeanUtils.copyProperties(record, vo);
//
//                voList.add(vo);
//            }
//        }
//
//        IPage<InvoiceVo> voIPage = PageUtil.copyPage(iPage, voList);
        Page<Invoice> initPage = PageUtil.initPage(invoicePageBo.getPage(), invoicePageBo.getLimit());
        IPage<InvoiceVo> iPage = baseMapper.pageInfo(initPage, invoicePageBo);
        return Result.success(iPage);
    }

    @Override
    public Result<InvoiceVo> info(InvoiceInfoBo invoiceInfoBo) {
        Invoice invoice = this.getById(invoiceInfoBo.getId());
        if (Objects.isNull(invoice)) {
            throw new SqxException("信息不存在");
        }

        InvoiceVo vo = new InvoiceVo();
        BeanUtils.copyProperties(invoice, vo);
        return Result.success(vo);
    }

    @Override
    public Result<Void> updateInfo(InvoiceUpdateBo invoiceUpdateBo) {
        Invoice invoice = new Invoice();
        BeanUtils.copyProperties(invoiceUpdateBo, invoice);

        this.updateById(invoice);
        return Result.success();
    }

    @Override
    public Result<Void> delete(InvoiceInfoBo invoiceInfoBo) {
        this.removeById(invoiceInfoBo.getId());
        return Result.success();
    }

    @Override
    public Result orderList(Invoice invoice, Long userId) {
        Page<CarOrder> pages;
        if (invoice.getPage() != null && invoice.getLimit() != null) {
            pages = new Page<>(invoice.getPage(), invoice.getLimit());
        } else {
            pages = new Page<>(1, Integer.MAX_VALUE);
        }
        // 1. 构建查询条件
        LambdaQueryWrapper<CarOrder> wrapper = new LambdaQueryWrapper<CarOrder>()
                .eq(CarOrder::getUserId, userId)
                .eq(CarOrder::getIsInvoice, 1);
        if (StringUtils.isNotBlank(invoice.getStartTime()) && StringUtils.isNotBlank(invoice.getEndTime())) {
            // ge = Greater or Equal (>=), le = Less or Equal (<=)
            wrapper.ge(CarOrder::getCreateTime, invoice.getStartTime())
                    .le(CarOrder::getCreateTime, invoice.getEndTime());
        }
        wrapper.eq(CarOrder::getOrderStatus, 4);
        wrapper.orderByDesc(CarOrder::getCreateTime);
        Page<CarOrder> carOrders = carOrderMapper.selectPage(pages, wrapper);
        return Result.success(carOrders);
    }

    @Override
    public Result<Void> batchSave(Invoice invoice) {
        String[] split = invoice.getOrderIds().trim().split(",");
        for (String orderId : split) {
            carOrderMapper.update(new CarOrder(), new LambdaUpdateWrapper<CarOrder>()
                    .eq(CarOrder::getId, orderId)
                    .set(CarOrder::getIsInvoice, 2));
            long count = baseMapper.selectCount(new LambdaQueryWrapper<Invoice>()
                    .eq(Invoice::getOrderId, orderId));
            if (count > 0) {
                log.error("订单" + orderId + "您已经申请开具发票，请勿重复提交！");
                continue;
            }
            Invoice invoices = new Invoice();
            BeanUtils.copyProperties(invoice, invoices);
            invoices.setStatus(1);
            invoice.setOrderId(Long.valueOf(orderId));
            this.save(invoices);
        }
        return Result.success();
    }

    @Override
    public Result<Void> updateStatus(InvoiceInfoBo invoiceInfoBo) {
        Invoice invoice = this.getById(invoiceInfoBo.getId());
        if (Objects.isNull(invoice)) {
            throw new BizException("发票信息不存在");
        }
        this.update(new Invoice(), new LambdaUpdateWrapper<Invoice>()
                .eq(Invoice::getId, invoiceInfoBo.getId())
                .set(Invoice::getStatus, invoiceInfoBo.getStatus())
        );
        if (2 == invoiceInfoBo.getStatus()) {
            carOrderMapper.update(new CarOrder(), new LambdaUpdateWrapper<CarOrder>()
                    .eq(CarOrder::getId, invoice.getOrderId())
                    .set(CarOrder::getIsInvoice, 3));
        }
        return Result.success();
    }
}
