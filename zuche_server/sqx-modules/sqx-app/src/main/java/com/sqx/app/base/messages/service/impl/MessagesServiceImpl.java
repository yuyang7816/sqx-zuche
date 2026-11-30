package com.sqx.app.base.messages.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.vo.MessagesVo;
import com.sqx.app.base.messages.db.service.IMessagesService;
import com.sqx.app.base.messages.domain.bo.MessagesInfoBo;
import com.sqx.app.base.messages.domain.bo.MessagesPageBo;
import com.sqx.app.base.messages.domain.bo.MessagesSaveBo;
import com.sqx.app.base.messages.domain.bo.MessagesUpdateBo;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.messages.service.MessagesService;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.common.core.domain.Result;
import com.sqx.common.core.exception.BizException;
import com.sqx.common.mybatis.utils.PageUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 消息信息表 服务实现类
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-15 16:28:04
 */
@Service
public class MessagesServiceImpl implements MessagesService {

    @Resource
    private IMessagesService iMessagesService;

    @Resource
    private MessagesMapper messagesMapper;

    @Resource
    private UserMapper userMapper;

    @Override
    public void saveInfo(MessagesSaveBo messagesSaveBo) {
        Messages messages = new Messages();
        BeanUtils.copyProperties(messagesSaveBo, messages);

        iMessagesService.save(messages);
    }

    @Override
    public IPage<MessagesVo> pageInfo(MessagesPageBo messagesPageBo) {
        Page<Messages> initPage = PageUtil.initPage(messagesPageBo.getPage(), messagesPageBo.getLimit());

        IPage<MessagesVo> voIPage = iMessagesService.pageInfo(initPage, messagesPageBo);
        return voIPage;
    }

    @Override
    public MessagesVo info(MessagesInfoBo messagesInfoBo) {
        Messages messages = iMessagesService.getById(messagesInfoBo.getId());
        if (Objects.isNull(messages)) {
            throw new BizException("信息不存在");
        }
        MessagesVo vo = new MessagesVo();
        BeanUtils.copyProperties(messages, vo);
        return vo;
    }

    @Override
    public void updateInfo(MessagesUpdateBo messagesUpdateBo) {
        Messages messages = new Messages();
        BeanUtils.copyProperties(messagesUpdateBo, messages);

        iMessagesService.updateById(messages);
    }

    @Override
    public void delete(MessagesInfoBo messagesInfoBo) {
        iMessagesService.removeById(messagesInfoBo.getId());
    }

    private static final int IM_TYPE = 4;

    @Override
    public Integer readCount(Long userId) {
        Map<String, Integer> detail = readCountDetail(userId);
        return detail.get("chatCount") + detail.get("messageCount");
    }

    @Override
    public Map<String, Integer> readCountDetail(Long userId) {
        int chatCount = messagesMapper.selectCount(new LambdaQueryWrapper<Messages>()
                .eq(Messages::getType, IM_TYPE)
                .eq(Messages::getUserId, userId)
                .eq(Messages::getIsRead, 0)).intValue();
        int messageCount = messagesMapper.selectCount(new LambdaQueryWrapper<Messages>()
                .ne(Messages::getType, IM_TYPE)
                .eq(Messages::getUserId, userId)
                .eq(Messages::getIsRead, 0)).intValue();
        Map<String, Integer> map = new HashMap<>();
        map.put("chatCount", chatCount);
        map.put("messageCount", messageCount);
        return map;
    }

    @Override
    public Result deleteAccount(Messages messages, Long userId) {
        UserEntity userEntity = userMapper.selectById(userId);
        if (Objects.isNull(userEntity)) {
            return Result.failed("用户不存在，请重新登录");
        }
        Messages message = new Messages();
        message.setUserId(userId);
        message.setUserName(userEntity.getUserName());
        message.setIsRead(0);
        message.setTitle("注销消息");
        message.setContent("您正在注销账号");
        if (Objects.isNull(messages.getType()) || messages.getType() != 3) {
            return Result.failed("注销类型不正确，请检查！");
        }
        message.setType(messages.getType());
        message.setAuditStatus(0);
        long count = messagesMapper.selectCount(new QueryWrapper<Messages>()
                .eq("user_id", userId).eq("type", messages.getType()));
        if (count > 0) {
            return Result.failed("注销申请已提交,请勿重复提交");
        }
        message.setCreateTime(LocalDateTime.now());
        messagesMapper.insert(message);
        return Result.success();
    }

    @Override
    public Result auditAccount(MessagesUpdateBo messagesUpdateBo) {
        Messages messages = messagesMapper.selectById(messagesUpdateBo.getId());
        if (messages == null) {
            return Result.failed("注销消息不存在");
        }
        if (messages.getUserId() != null) {
            UserEntity user = userMapper.selectById(messages.getUserId());
            if (user != null) {
                if (messagesUpdateBo.getAuditStatus() == 1) {
                    user.setIsDelete(1);
                    userMapper.updateById(user);
                }
            }
        }
        messages.setAuditStatus(messagesUpdateBo.getAuditStatus());
        if (StringUtils.isNotBlank(messagesUpdateBo.getAuditRemark())) {
            messages.setAuditRemark(messagesUpdateBo.getAuditRemark());
        }
        messagesMapper.updateById(messages);
        return Result.success();
    }
}
