package com.sqx.app.verifySheet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.utils.CommaSeparatedStringToListConverter;
import com.sqx.app.verifySheet.db.mapper.CarVerifySheetMapper;
import com.sqx.app.verifySheet.db.service.ICarVerifySheetService;
import com.sqx.app.verifySheet.domain.CarVerifySheet;
import com.sqx.app.verifySheet.domain.bo.VerifySheetInfoBo;
import com.sqx.app.verifySheet.domain.bo.VerifySheetPageBo;
import com.sqx.app.verifySheet.domain.bo.VerifySheetSaveBo;
import com.sqx.app.verifySheet.domain.vo.VerifySheetInfoVo;
import com.sqx.app.verifySheet.service.VerifySheetService;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.SqxException;
import com.sqx.common.mybatis.utils.PageUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/9/20
 */
@Slf4j
@Service
public class VerifySheetServiceImpl implements VerifySheetService {

    @Resource
    private ICarVerifySheetService verifySheetService;

    @Resource
    private CarVerifySheetMapper carVerifySheetMapper;

    @Resource
    private CarOrderMapper carOrderMapper;

    @Override
    public Result<Void> save(VerifySheetSaveBo verifySheetSaveBo) {
        if (verifySheetSaveBo.getOrderId() == null) {
            return Result.failed("订单id不能为空");
        }
        if (verifySheetSaveBo.getShopId() == null) {
            return Result.failed("店铺id不能为空");
        }
        if (verifySheetSaveBo.getCarInfoId() == null) {
            return Result.failed("车辆id不能为空");
        }
        if (verifySheetSaveBo.getUserId() == null) {
            return Result.failed("用户id不能为空");
        }
        if (verifySheetSaveBo.getType() == null) {
            return Result.failed("验车单类型不能为空");
        }
        if (verifySheetSaveBo.getMileage() == null) {
            return Result.failed("请填写里程");
        }
        if (verifySheetSaveBo.getOilNum() == null) {
            return Result.failed("请填写油(电)量");
        }
        if (StringUtils.isBlank(verifySheetSaveBo.getCarInfoImg())) {
            return Result.failed("请上传车辆油(电)表正面图");
        }
        if (StringUtils.isBlank(verifySheetSaveBo.getVerifyImg())) {
            return Result.failed("请上传验车图");
        }

        CarOrder order = carOrderMapper.selectById(verifySheetSaveBo.getOrderId());
        if (order == null) {
            return Result.failed("订单不存在");
        }
        if (!Objects.equals(order.getShopId(), verifySheetSaveBo.getShopId())) {
            return Result.failed("订单与店铺不匹配");
        }
        if (!Objects.equals(order.getUserId(), verifySheetSaveBo.getUserId())) {
            verifySheetSaveBo.setUserId(order.getUserId());
        }
        if (verifySheetSaveBo.getPredeterminedTime() == null) {
            LocalDateTime plannedTime = Objects.equals(verifySheetSaveBo.getType(), 2)
                    ? order.getBackTime() : order.getTakeTime();
            verifySheetSaveBo.setPredeterminedTime(plannedTime);
        }
        if (verifySheetSaveBo.getActualTime() == null) {
            return Result.failed("请选择实际验车时间");
        }

        CarVerifySheet oldSheet = carVerifySheetMapper.selectOne(new LambdaQueryWrapper<CarVerifySheet>()
                .eq(CarVerifySheet::getOrderId, verifySheetSaveBo.getOrderId())
                .eq(CarVerifySheet::getType, verifySheetSaveBo.getType())
                .last("limit 1"));
        CarVerifySheet verifySheet = new CarVerifySheet();
        BeanUtils.copyProperties(verifySheetSaveBo, verifySheet);
        try {
            if (oldSheet != null) {
                verifySheet.setId(oldSheet.getId());
                verifySheetService.updateById(verifySheet);
            } else {
                verifySheetService.save(verifySheet);
            }
        } catch (Exception e) {
            log.error("保存验车单失败, orderId={}, type={}", verifySheetSaveBo.getOrderId(), verifySheetSaveBo.getType(), e);
            return Result.failed("保存验车单失败，请稍后重试");
        }
        return Result.success();
    }

    @Override
    public Result<IPage<VerifySheetInfoVo>> page(VerifySheetPageBo verifySheetPageBo) {
        Page<CarVerifySheet> initPage = PageUtil.initPage(verifySheetPageBo.getPage(), verifySheetPageBo.getLimit());

        QueryWrapper<CarVerifySheet> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(verifySheetPageBo.getUserId()), CarVerifySheet::getUserId, verifySheetPageBo.getUserId())
                .eq(Objects.nonNull(verifySheetPageBo.getShopId()), CarVerifySheet::getShopId, verifySheetPageBo.getShopId())
                .eq(Objects.nonNull(verifySheetPageBo.getCarInfoId()), CarVerifySheet::getCarInfoId, verifySheetPageBo.getCarInfoId())
                .eq(Objects.nonNull(verifySheetPageBo.getOrderId()), CarVerifySheet::getOrderId, verifySheetPageBo.getOrderId())
                .eq(Objects.nonNull(verifySheetPageBo.getType()), CarVerifySheet::getType, verifySheetPageBo.getType())
                .orderByDesc(CarVerifySheet::getCreateTime);

        IPage<CarVerifySheet> verifySheetIPage = verifySheetService.page(initPage, queryWrapper);
        List<VerifySheetInfoVo> voList = new ArrayList<>();
        if (CollectionUtils.isNotEmpty(verifySheetIPage.getRecords())) {
            for (CarVerifySheet verifySheet : verifySheetIPage.getRecords()) {
                VerifySheetInfoVo vo = new VerifySheetInfoVo();
                BeanUtils.copyProperties(verifySheet, vo);

                voList.add(vo);
            }
        }

        IPage<VerifySheetInfoVo> voIPage = PageUtil.copyPage(verifySheetIPage, voList);
        return Result.success(voIPage);
    }

    @Override
    public Result<VerifySheetInfoVo> info(VerifySheetInfoBo verifySheetInfoBo) {
        CarVerifySheet verifySheet = verifySheetService.getById(verifySheetInfoBo.getVerifySheetId());
        if (Objects.isNull(verifySheet)) {
            log.error("验车单信息不存在，id: {}", verifySheetInfoBo.getVerifySheetId());
            throw new SqxException("ERROR_50002"); // 信息不存在
        }

        VerifySheetInfoVo vo = new VerifySheetInfoVo();
        BeanUtils.copyProperties(verifySheet, vo);
        vo.setCarInfoImgList(CommaSeparatedStringToListConverter.convert(vo.getCarInfoImg()));
        vo.setVerifyImgList(CommaSeparatedStringToListConverter.convert(vo.getVerifyImg()));

        return Result.success(vo);
    }
}
