package com.sqx.app.vip.plan.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.vip.plan.domain.vo.VipPlanVo;
import com.sqx.app.vip.plan.service.VipPlanService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 会员套餐	 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-07 16:51:13
 */
@Tag(name = "用户端-会员套餐	", description = "用户端-会员套餐	")
@RestController
@RequestMapping("/app/vipPlan")
public class AppVipPlanController {

    @Resource
    private VipPlanService vipPlanService;

    @Resource
    private UserMapper userMapper;

    /**
     * 列表
     */
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = VipPlanVo.class)))
    @PostMapping("list")
    public Result<List<VipPlanVo>> page() {
        List<VipPlanVo> voList = vipPlanService.list();
        return Result.success(voList);
    }


    /**
     * 会员到期检测
     */
    @Scheduled(cron = "0/2 * * * * ?")
    public void userVipCheck() {
        // is_vip = 1 且 vip_end_time < 当前时间  筛选已过期的用户
        UpdateWrapper<UserEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("is_vip", 1)
                .lt("vip_end_time", LocalDateTime.now());
        updateWrapper.set("is_vip", 0);
        updateWrapper.set("user_type", 1);
        int updateCount = userMapper.update(null, updateWrapper);
        if (updateCount > 0) {
            System.out.println("定时任务：本次共有 " + updateCount + " 位用户会员已过期，状态已更新。");
        }
    }


}
