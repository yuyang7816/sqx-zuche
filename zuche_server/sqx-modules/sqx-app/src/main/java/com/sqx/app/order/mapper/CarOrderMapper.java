package com.sqx.app.order.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.order.domain.bo.OrderInfoBo;
import com.sqx.app.order.domain.bo.OrderPageBo;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.domain.vo.OrderInfoVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author Administrator
 * @description 针对表【car_order(订单)】的数据库操作Mapper
 * @createDate 2024-09-14 14:42:10
 * @Entity com.sqx.domain.repository.entity.CarOrder
 */
@Mapper
public interface CarOrderMapper extends BaseMapper<CarOrder> {

    IPage<OrderInfoVo> getPage(Page<CarOrder> initPage,
                               @Param("param") OrderPageBo orderPageBo);

    OrderInfoVo getInfo(@Param("param") OrderInfoBo orderInfoBo);

    BigDecimal selectTodayMoney(@Param("shopId") Long shopId);

    BigDecimal selectMonthMoney(@Param("shopId") Long shopId);

    BigDecimal selectFundsByUserId(@Param("userId") Long userId);

    IPage<OrderInfoVo> getPages(Page<CarOrder> initPage,
                                @Param("param") OrderPageBo orderPageBo);

    BigDecimal sumAmount(@Param("startTime") LocalDateTime startTime,
                         @Param("endTime")LocalDateTime endTime);
}




