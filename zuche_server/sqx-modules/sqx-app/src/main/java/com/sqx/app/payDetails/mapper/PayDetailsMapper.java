package com.sqx.app.payDetails.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.payDetails.domain.bo.PayDetailsPageBo;
import com.sqx.app.payDetails.domain.entity.PayDetails;
import com.sqx.app.payDetails.domain.vo.PayDetailsVo;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户支付详情 Mapper 接口
 * </p>
 *
 * @author sqx
 * @since 2025-02-19 15:47:10
 */
public interface PayDetailsMapper extends BaseMapper<PayDetails> {


    IPage<PayDetailsVo> pageInfo(Page<PayDetails> initPage,
                                 @Param("param") PayDetailsPageBo payDetailsPageBo);

    int updateState(@Param("id") Long id,
                    @Param("state") Integer state,
                    @Param("time") String time,
                    @Param("tradeNo") String tradeNo);

    PayDetails selectByOrderNo(@Param("orderNo") String orderNo);

    BigDecimal sumAmount(@Param("channel") String channel,
                         @Param("startTime") LocalDateTime startTime,
                         @Param("endTime") LocalDateTime endTime);

    List<Map<String, Object>> sumAmount1(@Param("startTime") LocalDateTime startTime,
                                         @Param("endTime") LocalDateTime endTime);
}
