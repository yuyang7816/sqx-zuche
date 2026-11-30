package com.sqx.app.im.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.sqx.app.base.auth.auth.annotation.Login;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.information.info.domain.vo.InformationInfoVo;
import com.sqx.app.information.info.service.ICarInformationService;
import com.sqx.app.order.domain.entity.CarOrder;
import com.sqx.app.order.mapper.CarOrderMapper;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.common.core.domain.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户与商家 IM（复用 messages 表，type=4）
 */
@Tag(name = "用户端-IM私信", description = "用户与商家IM")
@RestController
@RequestMapping("/app/im")
public class AppImController {

    private static final int IM_TYPE = 4;

    @Resource
    private MessagesMapper messagesMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private CarShopMapper carShopMapper;

    @Resource
    private CarOrderMapper carOrderMapper;

    @Resource
    private ICarInformationService carInformationService;

    @Login
    @Operation(summary = "发送私信")
    @PostMapping("send")
    public Result send(@RequestAttribute Long userId, @RequestBody Map<String, Object> body) {
        Long shopId = body.get("shopId") == null ? null : Long.valueOf(String.valueOf(body.get("shopId")));
        Long toUserId = body.get("toUserId") == null ? null : Long.valueOf(String.valueOf(body.get("toUserId")));
        String content = body.get("content") == null ? null : String.valueOf(body.get("content")).trim();
        if (shopId == null || toUserId == null) {
            return Result.failed("参数不完整");
        }
        if (StringUtils.isBlank(content)) {
            return Result.failed("请输入消息内容");
        }
        if (Objects.equals(userId, toUserId)) {
            return Result.failed("不能给自己发消息");
        }
        CarShop shop = carShopMapper.selectById(shopId);
        if (shop == null) {
            return Result.failed("门店不存在");
        }
        // 发送方必须是下单用户，或该门店老板
        boolean isShopOwner = Objects.equals(shop.getUserId(), userId);
        boolean isPeerShopOwner = Objects.equals(shop.getUserId(), toUserId);
        if (!isShopOwner && !isPeerShopOwner) {
            return Result.failed("无权向该会话发消息");
        }
        UserEntity fromUser = userMapper.selectById(userId);
        UserEntity toUser = userMapper.selectById(toUserId);
        if (fromUser == null || toUser == null) {
            return Result.failed("用户不存在");
        }

        Messages msg = new Messages();
        msg.setType(IM_TYPE);
        msg.setUserId(toUserId);
        msg.setUserName(fromUser.getUserName());
        msg.setTitle(isShopOwner ? (shop.getShopName() + "商家") : fromUser.getUserName());
        msg.setContent(content);
        msg.setUrl(String.valueOf(userId)); // 发送方
        msg.setDataId(shopId);
        msg.setIsRead(0);
        msg.setCreateTime(LocalDateTime.now());
        msg.setUpdateTime(LocalDateTime.now());
        messagesMapper.insert(msg);

        Map<String, Object> vo = new HashMap<>();
        vo.put("id", msg.getId());
        vo.put("content", msg.getContent());
        vo.put("fromUserId", userId);
        vo.put("toUserId", toUserId);
        vo.put("shopId", shopId);
        vo.put("createTime", msg.getCreateTime());
        vo.put("mine", true);
        return Result.success(vo);
    }

    @Login
    @Operation(summary = "会话消息列表")
    @PostMapping("history")
    public Result history(@RequestAttribute Long userId, @RequestBody Map<String, Object> body) {
        Long shopId = body.get("shopId") == null ? null : Long.valueOf(String.valueOf(body.get("shopId")));
        Long peerUserId = body.get("peerUserId") == null ? null : Long.valueOf(String.valueOf(body.get("peerUserId")));
        int page = body.get("page") == null ? 1 : Integer.parseInt(String.valueOf(body.get("page")));
        int limit = body.get("limit") == null ? 50 : Integer.parseInt(String.valueOf(body.get("limit")));
        if (shopId == null || peerUserId == null) {
            return Result.failed("参数不完整");
        }

        // 双方互发：我是接收方且对方是发送方，或我是发送方且对方是接收方
        List<Messages> list = messagesMapper.selectList(new LambdaQueryWrapper<Messages>()
                .eq(Messages::getType, IM_TYPE)
                .eq(Messages::getDataId, shopId)
                .and(w -> w
                        .and(a -> a.eq(Messages::getUserId, userId).eq(Messages::getUrl, String.valueOf(peerUserId)))
                        .or(b -> b.eq(Messages::getUserId, peerUserId).eq(Messages::getUrl, String.valueOf(userId)))
                )
                .orderByAsc(Messages::getId)
                .last("limit " + Math.min(limit * page, 500)));

        // 标记对方发给我的为已读
        messagesMapper.update(null, new LambdaUpdateWrapper<Messages>()
                .eq(Messages::getType, IM_TYPE)
                .eq(Messages::getDataId, shopId)
                .eq(Messages::getUserId, userId)
                .eq(Messages::getUrl, String.valueOf(peerUserId))
                .eq(Messages::getIsRead, 0)
                .set(Messages::getIsRead, 1));

        List<Map<String, Object>> records = list.stream().map(m -> {
            Map<String, Object> row = new HashMap<>();
            Long fromId = m.getUrl() == null ? null : Long.valueOf(m.getUrl());
            row.put("id", m.getId());
            row.put("content", m.getContent());
            row.put("fromUserId", fromId);
            row.put("toUserId", m.getUserId());
            row.put("shopId", m.getDataId());
            row.put("createTime", m.getCreateTime());
            row.put("mine", Objects.equals(fromId, userId));
            row.put("title", m.getTitle());
            return row;
        }).collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("records", records);
        result.put("page", page);
        result.put("limit", limit);
        Long orderId = body.get("orderId") == null ? null : Long.valueOf(String.valueOf(body.get("orderId")));
        CarOrder order = resolveOrder(userId, shopId, peerUserId, orderId);
        if (order != null) {
            result.put("orderInfo", buildOrderVo(order));
        }
        return Result.success(result);
    }

    @Login
    @Operation(summary = "会话关联订单")
    @PostMapping("orderContext")
    public Result orderContext(@RequestAttribute Long userId, @RequestBody Map<String, Object> body) {
        Long shopId = body.get("shopId") == null ? null : Long.valueOf(String.valueOf(body.get("shopId")));
        Long peerUserId = body.get("peerUserId") == null ? null : Long.valueOf(String.valueOf(body.get("peerUserId")));
        Long orderId = body.get("orderId") == null ? null : Long.valueOf(String.valueOf(body.get("orderId")));
        if (shopId == null || peerUserId == null) {
            return Result.failed("参数不完整");
        }
        CarOrder order = resolveOrder(userId, shopId, peerUserId, orderId);
        if (order == null) {
            return Result.success(null);
        }
        return Result.success(buildOrderVo(order));
    }

    @Login
    @Operation(summary = "会话列表")
    @PostMapping("conversations")
    public Result conversations(@RequestAttribute Long userId) {
        List<Messages> list = messagesMapper.selectList(new LambdaQueryWrapper<Messages>()
                .eq(Messages::getType, IM_TYPE)
                .and(w -> w.eq(Messages::getUserId, userId).or().eq(Messages::getUrl, String.valueOf(userId)))
                .orderByDesc(Messages::getId)
                .last("limit 200"));

        Map<String, Map<String, Object>> map = new LinkedHashMap<>();
        for (Messages m : list) {
            Long fromId = m.getUrl() == null ? null : Long.valueOf(m.getUrl());
            Long toId = m.getUserId();
            Long peerId = Objects.equals(fromId, userId) ? toId : fromId;
            Long shopId = m.getDataId();
            if (peerId == null || shopId == null) {
                continue;
            }
            String key = shopId + "_" + peerId;
            if (map.containsKey(key)) {
                continue;
            }
            CarShop shop = carShopMapper.selectById(shopId);
            UserEntity peer = userMapper.selectById(peerId);
            Map<String, Object> row = new HashMap<>();
            row.put("shopId", shopId);
            row.put("peerUserId", peerId);
            row.put("shopName", shop == null ? "" : shop.getShopName());
            row.put("shopCover", shop == null ? "" : shop.getShopImg());
            row.put("peerName", peer == null ? (m.getTitle() == null ? "用户" : m.getTitle()) : peer.getUserName());
            row.put("peerAvatar", peer == null ? "" : peer.getAvatar());
            row.put("lastContent", m.getContent());
            row.put("lastTime", m.getCreateTime());
            long unread = messagesMapper.selectCount(new LambdaQueryWrapper<Messages>()
                    .eq(Messages::getType, IM_TYPE)
                    .eq(Messages::getDataId, shopId)
                    .eq(Messages::getUserId, userId)
                    .eq(Messages::getUrl, String.valueOf(peerId))
                    .eq(Messages::getIsRead, 0));
            row.put("unread", unread);
            CarOrder order = resolveOrder(userId, shopId, peerId, null);
            if (order != null) {
                row.put("orderId", order.getId());
                row.put("orderNo", order.getOrderNo());
                row.put("orderStatus", order.getOrderStatus());
                row.put("orderStatusText", orderStatusText(order.getOrderStatus()));
            }
            map.put(key, row);
        }
        return Result.success(new ArrayList<>(map.values()));
    }

    private CarOrder resolveOrder(Long userId, Long shopId, Long peerUserId, Long orderId) {
        if (shopId == null || peerUserId == null) {
            return null;
        }
        CarShop shop = carShopMapper.selectById(shopId);
        Long customerUserId;
        if (shop != null && Objects.equals(shop.getUserId(), userId)) {
            customerUserId = peerUserId;
        } else if (shop != null && Objects.equals(shop.getUserId(), peerUserId)) {
            customerUserId = userId;
        } else {
            customerUserId = userId;
        }
        if (orderId != null) {
            CarOrder order = carOrderMapper.selectById(orderId);
            if (order != null
                    && Objects.equals(order.getShopId(), shopId)
                    && Objects.equals(order.getUserId(), customerUserId)) {
                return order;
            }
        }
        return carOrderMapper.selectOne(new LambdaQueryWrapper<CarOrder>()
                .eq(CarOrder::getShopId, shopId)
                .eq(CarOrder::getUserId, customerUserId)
                .orderByDesc(CarOrder::getId)
                .last("limit 1"));
    }

    private Map<String, Object> buildOrderVo(CarOrder order) {
        Map<String, Object> vo = new HashMap<>();
        vo.put("orderId", order.getId());
        vo.put("orderNo", order.getOrderNo());
        vo.put("orderStatus", order.getOrderStatus());
        vo.put("orderStatusText", orderStatusText(order.getOrderStatus()));
        vo.put("renterName", order.getRenterName());
        vo.put("renterPhone", order.getRenterPhone());
        vo.put("takeTime", order.getTakeTime());
        vo.put("backTime", order.getBackTime());
        vo.put("rentDays", order.getRentDays());
        vo.put("leasePrice", order.getLeasePrice());
        vo.put("depositPrice", order.getDepositPrice());
        if (order.getCarInfoId() != null) {
            InformationInfoVo car = carInformationService.getInfo(order.getCarInfoId());
            if (car != null) {
                vo.put("carModel", car.getModelName());
                vo.put("carCover", car.getCover());
                vo.put("carPlate", car.getLicencePlate());
            }
        }
        return vo;
    }

    private String orderStatusText(Integer status) {
        if (status == null) {
            return "";
        }
        switch (status) {
            case 1: return "待支付";
            case 2: return "待取车";
            case 3: return "进行中";
            case 4: return "已还车";
            case 5: return "已逾期";
            case 6: return "已延时";
            case 7: return "已取消";
            case 8: return "待审核";
            case 9: return "审核拒绝";
            default: return "未知";
        }
    }
}
