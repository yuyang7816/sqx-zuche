package com.sqx.app.base.user.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.constants.BaseConstant;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.bo.DeleteUserBO;
import com.sqx.app.base.user.domain.bo.ListUserBO;
import com.sqx.app.base.user.domain.bo.MemberUserBO;
import com.sqx.app.base.user.domain.bo.UpdateUserBO;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.domain.vo.UserVo;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.order.domain.entity.PointRecords;
import com.sqx.app.order.mapper.PointRecordsMapper;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * @author chengming
 * @since 2025/4/24
 */
@Tag(name = "管理端-用户", description = "管理端-用户")
@RestController
@RequestMapping(BaseConstant.BASE_ADMIN_PREFIX + "/user")
public class AdminUserController {

    @Resource
    private UserService userService;

    @Resource
    private UserMapper userMapper;

    @Resource
    private PointRecordsMapper pointRecordsMapper;

    @Operation(summary = "用户列表")
    @PostMapping("list")
    public Result<Page<UserEntity>> list(@RequestBody @Validated ListUserBO listUserBO) {
        Page<UserEntity> userEntityList = userService.list(listUserBO);
        return Result.success(userEntityList);
    }

    @Operation(summary = "用户信息")
    @GetMapping("info")
    public Result<UserVo> info(@NotNull(message = "用户id不能为空") Long userId) {
        return userService.info(userId);
    }

    @Operation(summary = "修改用户信息")
    @PostMapping("update")
    public Result<Page<UserEntity>> update(@RequestBody @Validated UpdateUserBO updateUserBO) {
        UserEntity userEntity1 = userMapper.selectById(updateUserBO.getUserId());
        if (updateUserBO.getPoints() != null) {
            if (updateUserBO.getType() == 1) {
                userEntity1.setPoints(userEntity1.getPoints() + updateUserBO.getPoints());
                PointRecords pointRecords = new PointRecords();
                pointRecords.setUserId(updateUserBO.getUserId());
                pointRecords.setPointsAmount(updateUserBO.getPoints());
                pointRecords.setPointDescription("系统增加积分");
                pointRecords.setPointsType(1);
                pointRecords.setCreateTime(LocalDateTime.now());
                pointRecordsMapper.insert(pointRecords);
            } else {
                userEntity1.setPoints(userEntity1.getPoints() - updateUserBO.getPoints());
                if (userEntity1.getPoints() <= 0) {
                    userEntity1.setPoints(0);
                }
                PointRecords pointRecords = new PointRecords();
                pointRecords.setUserId(updateUserBO.getUserId());
                pointRecords.setPointsAmount(updateUserBO.getPoints());
                pointRecords.setPointDescription("系统减少积分");
                pointRecords.setPointsType(2);
                pointRecords.setCreateTime(LocalDateTime.now());
                pointRecordsMapper.insert(pointRecords);
            }
            userMapper.updateById(userEntity1);
        } else {
            userService.update(updateUserBO);
        }
        return Result.success();
    }

    @Operation(summary = "删除用户信息")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated DeleteUserBO deleteUserBO) {
        userService.delete(deleteUserBO);
        return Result.success();
    }

    @Operation(summary = "给用户开通或取消会员")
    @PostMapping("becomeMember")
    public Result becomeMember(@RequestBody MemberUserBO memberUserBO) {
       return userService.becomeMember(memberUserBO);
    }


}
