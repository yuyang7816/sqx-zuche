package com.sqx.app.sysComplaint.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.utils.BaiDuUtils;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.sysComplaint.db.mapper.ComplaintMapper;
import com.sqx.app.sysComplaint.db.mapper.IllegalTypeMapper;
import com.sqx.app.sysComplaint.domain.entity.IllegalType;
import com.sqx.app.sysComplaint.domain.entity.SysComplaint;
import com.sqx.app.sysComplaint.service.ComplaintService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.mybatis.utils.PageUtils;
import com.sqx.system.db.mapper.SysConfigDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class ComplaintServiceImpl extends ServiceImpl<ComplaintMapper, SysComplaint> implements ComplaintService {

    @Resource
    private IllegalTypeMapper illegalTypeMapper;
    @Resource
    private CarOrderMapper carOrderMapper;
    @Resource
    private SysConfigDao sysConfigDao;

    @Override
    public Result findAllComplaint(Long userId, Integer illegalId, Integer complaintState, Integer page, Integer limit, String userName) {
        Page<SysComplaint> pages = new Page<>(page, limit);
        PageUtils pageUtils = new PageUtils(baseMapper.findAppComplaint(pages, userId, null, complaintState, userName));
        return Result.success(pageUtils);
    }

    @Override
    public Result insertComplaint(SysComplaint sysComplaint) {
        //添加投诉记录
        CarOrder carOrder = carOrderMapper.selectOne(new LambdaQueryWrapper<CarOrder>()
                .eq(CarOrder::getOrderNo, sysComplaint.getOrderNumber()));
        if (carOrder != null) {
            IllegalType illegalType = illegalTypeMapper.selectOne(new LambdaQueryWrapper<IllegalType>()
                    .eq(IllegalType::getId, sysComplaint.getIllegalId()));
            if (illegalType == null){
                return Result.failed("请选择投诉类型");
            }
            String value = sysConfigDao.queryByKey("baidu_examine").getParamValue();
            if ("1".equals(value)) {
                if (sysComplaint.getWrongExplain() != null) {
                    if (BaiDuUtils.auditBaiDuText(sysComplaint.getWrongExplain())) {
                        return Result.failed("您发布的内容包含敏感词汇");
                    }
                    sysComplaint.setWrongExplain(sysComplaint.getWrongExplain());
                }
                if (StringUtils.isNotBlank(sysComplaint.getComplaintImg())){
                    if (BaiDuUtils.auditBaiDuImg(sysComplaint.getComplaintImg())) {
                        return Result.failed("您发布的图片不合规");
                    }
                }
            }
            sysComplaint.setIllegalId(sysComplaint.getIllegalId());
            sysComplaint.setUserId(sysComplaint.getUserId());
            sysComplaint.setOrderNumber(carOrder.getOrderNo());
            sysComplaint.setComplaintTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            sysComplaint.setComplaintState(5);
            sysComplaint.setOrderType(1);
            sysComplaint.setDefendantUserId(sysComplaint.getDefendantUserId());
            baseMapper.insert(sysComplaint);
            return Result.success();
        } else {
            return Result.failed("订单不存在！");
        }
    }

    @Override
    public Result findComplaint(Long userId, Long complaintId) {
        SysComplaint sysComplaint = baseMapper.findComplaint(complaintId);
        return Result.success(sysComplaint);
    }

    @Override
    public Result appealIndent(Long userId, SysComplaint sysComplaint) {
        sysComplaint.setComplaintState(2);
        sysComplaint.setAppealTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        baseMapper.updateById(sysComplaint);
        return Result.success();
    }

    @Override
    public IPage<SysComplaint> findAllAppeal(Integer page, Integer limit, SysComplaint complaint) {
        Page<SysComplaint> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.findAllComplaint(pages, complaint);

    }

    @Override
    public IPage<SysComplaint> getUserComplaint(Long userId, Integer page, Integer limit, Integer complaintState, String userName) {
        Page<SysComplaint> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getUserComplaint(pages, userId, complaintState, userName);

    }

    @Override
    public Result updateCustomerComplaint(Long complaintId, Integer complaintState) {
        if (complaintState == 1) {
            //投诉通过，状态改为1
            SysComplaint sysComplaint = new SysComplaint();
            sysComplaint.setComplaintId(complaintId);
            sysComplaint.setComplaintState(1);
            baseMapper.updateById(sysComplaint);
        } else {
            //投诉未通过，修改投诉状态为6
            SysComplaint sysComplaint = new SysComplaint();
            sysComplaint.setComplaintId(complaintId);
            sysComplaint.setComplaintState(6);
            baseMapper.updateById(sysComplaint);
        }
        return Result.success();
    }

    @Override
    public Result updateComplaintState(SysComplaint sysComplaint) {
        baseMapper.updateById(sysComplaint);
        return Result.success();
    }

}
