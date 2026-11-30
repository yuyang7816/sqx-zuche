package com.sqx.app.base.messages.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.bo.MessagesInfoBo;
import com.sqx.app.base.messages.domain.bo.MessagesPageBo;
import com.sqx.app.base.messages.domain.bo.MessagesSaveBo;
import com.sqx.app.base.messages.domain.bo.MessagesUpdateBo;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.messages.domain.vo.MessagesVo;
import com.sqx.app.base.messages.service.MessagesService;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 消息信息表 前端控制器
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-15 16:28:04
 */
@Tag(name = "用户端-消息信息表", description = "用户端-消息信息表")
@RestController
@RequestMapping("/app/messages")
public class AppMessagesController {

    @Resource
    private MessagesService messagesService;

    @Resource
    private MessagesMapper messagesMapper;

    /**
     * 保存
     */
    @Operation(summary = "保存")
    @PostMapping("save")
    public Result<Void> save(@RequestBody @Validated MessagesSaveBo messagesSaveBo) {
        messagesService.saveInfo(messagesSaveBo);
        return Result.success();
    }

    /**
     * 列表
     */
    @Login
    @Operation(summary = "列表")
    @ApiResponse(content = @Content(schema = @Schema(implementation = MessagesVo.class)))
    @PostMapping("page")
    public Result<IPage<MessagesVo>> page(@RequestBody @Validated MessagesPageBo messagesPageBo, @RequestAttribute Long userId) {
        messagesPageBo.setUserId(userId);
        IPage<MessagesVo> voIPage = messagesService.pageInfo(messagesPageBo);
        messagesMapper.update(null, new LambdaUpdateWrapper<Messages>()
                .eq(Messages::getUserId, userId)
                .ne(Messages::getType, 4)
                .set(Messages::getIsRead, 1));
        return Result.success(voIPage);
    }

    /**
     * 信息
     */
    @Operation(summary = "信息")
    @ApiResponse(content = @Content(schema = @Schema(implementation = MessagesVo.class)))
    @PostMapping("info")
    public Result<MessagesVo> info(@RequestBody @Validated MessagesInfoBo messagesInfoBo) {
        MessagesVo vo = messagesService.info(messagesInfoBo);
        return Result.success(vo);
    }

    /**
     * 更新
     */
    @Operation(summary = "更新")
    @PostMapping("update")
    public Result<Void> update(@RequestBody @Validated MessagesUpdateBo messagesUpdateBo) {
        messagesService.updateInfo(messagesUpdateBo);
        return Result.success();
    }

    /**
     * 删除
     */
    @Operation(summary = "删除")
    @PostMapping("delete")
    public Result<Void> delete(@RequestBody @Validated MessagesInfoBo messagesInfoBo) {
        messagesService.delete(messagesInfoBo);
        return Result.success();
    }

    /**
     * 注销账号
     */
    @Login
    @Operation(summary = "注销账号")
    @PostMapping("deleteAccount")
    public Result deleteAccount(@RequestBody Messages messages, @RequestAttribute Long userId) {
        return messagesService.deleteAccount(messages, userId);
    }

    /**
     * 未读消息统计
     */
    @Login
    @Operation(summary = "未读消息统计")
    @PostMapping("readCount")
    public Result<Map<String, Integer>> readCount(@RequestAttribute Long userId) {
        return Result.success(messagesService.readCountDetail(userId));
    }

    /**
     * 查看最新一条消息
     */
    @Login
    @Operation(summary = "查看最新一条消息")
    @PostMapping("lastMessage")
    public Result lastMessage(@RequestAttribute Long userId) {
        List<Messages> vo = messagesMapper.selectList(new LambdaQueryWrapper<Messages>()
                .eq(Messages::getUserId, userId)
                .ne(Messages::getType, 4)
                .orderByDesc(Messages::getCreateTime));
        Messages vo1 = vo.stream().findFirst().orElse(null);
        return Result.success(vo1);
    }
}
