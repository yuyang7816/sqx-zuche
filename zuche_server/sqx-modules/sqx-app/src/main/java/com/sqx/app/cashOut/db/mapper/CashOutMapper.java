package com.sqx.app.cashOut.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.cashOut.domain.entity.CashOut;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author fang
 * @date 2020/7/8
 */
@Mapper
public interface CashOutMapper extends BaseMapper<CashOut> {

    List<CashOut> selectCashOutLimit3();

    Double selectCashOutSum(@Param("userId") Long userId,
                            @Param("startTime") Date startTime,
                            @Param("endTime") Date endTime);

    Double sumMoney(@Param("time") String time,
                    @Param("flag") Integer flag);

    Integer countMoney(@Param("time") String time,
                       @Param("flag") Integer flag);

    Integer stayMoney(@Param("time") String time,
                      @Param("flag") Integer flag);

    void updateMayMoney(@Param("type") Integer type,
                        @Param("userId") Long userId,
                        @Param("money") Double money);

    Double selectMayMoney(@Param("userId") Long userId);

    IPage<CashOut> selectAdminHelpProfit(@Param("pages") Page<CashOut> pages,
                                         @Param("startTime") String startTime,
                                         @Param("endTime") String endTime,
                                         @Param("cashOut") CashOut cashOut);

    Integer weiXinXCXMoney(@Param("time") String time,
                           @Param("flag") Integer flag);

    BigDecimal zfbMoney(@Param("time") String time,
                        @Param("flag") Integer flag);

    BigDecimal daiTXMoney(@Param("time") String time,
                          @Param("flag") Integer flag);

    BigDecimal yiTXMoney(@Param("time") String time,
                         @Param("flag") Integer flag);

    BigDecimal weiXinMoney(@Param("time") String time,
                           @Param("flag") Integer flag);

    BigDecimal refuseMoney(@Param("time") String time,
                           @Param("flag") Integer flag);

    Integer yiTXCount(@Param("time") String time,
                      @Param("flag") Integer flag);

    Integer zfbMoneyCount(@Param("time") String time,
                          @Param("flag") Integer flag);

    Integer refuseMoneyCount(@Param("time") String time,
                             @Param("flag") Integer flag);

    BigDecimal selectCountByUserId(@Param("userId") Long userId);

    /** 商户待处理提现（type=2, state 待审/通过） */
    BigDecimal selectMerchantPendingByUserId(@Param("userId") Long userId);

    BigDecimal selectMonthCash(@Param("userId") Long userId);
}
