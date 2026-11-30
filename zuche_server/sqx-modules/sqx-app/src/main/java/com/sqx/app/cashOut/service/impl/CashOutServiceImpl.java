package com.sqx.app.cashOut.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.base.messages.db.mapper.MessagesMapper;
import com.sqx.app.base.messages.domain.entity.Messages;
import com.sqx.app.base.user.db.mapper.UserMapper;
import com.sqx.app.base.user.domain.entity.UserEntity;
import com.sqx.app.base.user.service.UserService;
import com.sqx.app.cashOut.db.mapper.CashOutMapper;
import com.sqx.app.cashOut.domain.entity.CashOut;
import com.sqx.app.cashOut.service.CashOutService;
import com.sqx.app.referral.withdraw.db.mapper.WithdrawalAccountMapper;
import com.sqx.app.referral.withdraw.domain.entity.WithdrawalAccount;
import com.sqx.app.shop.db.mapper.CarShopMapper;
import com.sqx.app.shop.domain.CarShop;
import com.sqx.app.wallet.transaction.db.mapper.UserWalletTransactionMapper;
import com.sqx.app.wallet.transaction.domain.entity.UserWalletTransaction;
import com.sqx.app.wallet.wallet.db.mapper.UserWalletMapper;
import com.sqx.app.wallet.wallet.domain.entity.UserWallet;
import com.sqx.common.core.domain.Result;
import com.sqx.common.mybatis.utils.PageUtils;
import com.sqx.common.mybatis.utils.Query;
import com.sqx.system.db.entity.SysConfigEntity;
import com.sqx.system.db.mapper.SysConfigDao;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import weixin.popular.api.MessageAPI;
import weixin.popular.bean.message.templatemessage.TemplateMessage;
import weixin.popular.bean.message.templatemessage.TemplateMessageItem;
import weixin.popular.bean.message.templatemessage.TemplateMessageResult;
import weixin.popular.support.TokenManager;

import javax.websocket.SendResult;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 提现申请记录
 */
@Service
public class CashOutServiceImpl extends ServiceImpl<CashOutMapper, CashOut> implements CashOutService {

    /**
     * 提现申请记录
     */
    @Autowired
    private CashOutMapper cashOutMapper;
    /**
     * 通用配置
     */
    @Autowired
    private SysConfigDao sysConfigDao;

    @Autowired
    private WithdrawalAccountMapper withdrawalAccountMapper;

    @Autowired
    private UserWalletTransactionMapper userWalletTransactionMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserWalletMapper userWalletMapper;
    /**
     * app用户
     */
    @Autowired
    private UserService userService;
    @Autowired
    private MessagesMapper messageInfoDao;
    @Autowired
    private UserWalletTransactionMapper userMoneyDetailsService;
    @Autowired
    private CarShopMapper carShopMapper;

    @Override
    public PageUtils selectCashOutList(Map<String, Object> params) {
        String zhifubaoName = (String) params.get("zhifubaoName");
        String zhifubao = (String) params.get("zhifubao");
        String userId = String.valueOf(params.get("userId"));
        String classify = String.valueOf(params.get("classify"));
        String state = String.valueOf(params.get("state"));
        IPage<CashOut> page = this.page(
                new Query<CashOut>().getPage(params),
                new QueryWrapper<CashOut>()
                        .eq(StringUtils.isNotBlank(zhifubaoName), "zhifubao_name", zhifubaoName)
                        .eq(StringUtils.isNotBlank(zhifubao), "zhifubao", zhifubao)
                        .eq(StringUtils.isNotBlank(userId) && !"null".equals(userId), "user_id", userId)
                        .eq(StringUtils.isNotBlank(classify) && !"null".equals(classify) && "1".equals(classify), "classify", classify)
                        .eq(StringUtils.isNotBlank(state) && !"null".equals(state), "state", state)
                        .and(StringUtils.isNotBlank(classify) && !"null".equals(classify) && "2".equals(classify), wrapper -> wrapper.eq("classify", 2).or().eq("classify", 3))
                        .orderByDesc("id")
        );
        return new PageUtils(page);
    }


    @Override
    public CashOut selectById(Long id) {
        return cashOutMapper.selectById(id);
    }

    @Override
    public int saveBody(CashOut cashOut) {
        return cashOutMapper.insert(cashOut);
    }


    @Override
    public int update(CashOut cashOut) {
        return cashOutMapper.updateById(cashOut);
    }


    @Override
    public void cashOutSuccess(UserEntity userByWxId, String date, String money, String payWay, String url, Long cashId) {
        if (userByWxId != null) {
            Messages messageInfo = new Messages();
            messageInfo.setUserId(userByWxId.getUserId());
            messageInfo.setUserName(userByWxId.getUserName());
            messageInfo.setTitle("提现成功通知");
            messageInfo.setContent("您好，您的提现转账成功，请注意查收！提现金额【" + money + "元】！感谢您的使用！如有疑问请在公众号中发送您的问题联系客服");
            messageInfo.setType(2);
            messageInfo.setIsRead(0);
            messageInfo.setCreateTime(LocalDateTime.now());
            messageInfo.setDataId(cashId);
            messageInfoDao.insert(messageInfo);
            if (userByWxId.getClientid() != null) {
                userService.pushToSingle("提现成功通知", "您好，您的提现转账成功，请注意查收！提现金额【" + money + "元】！感谢您的使用！如有疑问请在公众号中发送您的问题联系客服", userByWxId.getClientid());
            }
//            CommonInfo three = commonInfoService.findOne(39);
//            String apkey = "";
//            if (three != null) {
//                apkey = three.getValue();
//            }
//            if (StringUtils.isNotBlank(userByWxId.getOpenId())) {
//                LinkedHashMap<String, TemplateMessageItem> data = new LinkedHashMap<>();
//                data.put("first", new TemplateMessageItem("您好，您的提现转账成功，请注意查收", "#d71345"));
//                data.put("keyword1", new TemplateMessageItem(money + " 元", "#d71345"));
//                data.put("keyword2", new TemplateMessageItem(date, "#d71345"));
//                data.put("remark", new TemplateMessageItem("感谢您的使用！如有疑问请在公众号中发送您的问题联系客服", null));
//                sendWxMessage(apkey, data, userByWxId.getOpenId(), url);
//            }
        }

    }

    /**
     * 拒绝退款通知
     *
     * @param
     * @param date
     * @param money
     * @param url
     */
    @Override
    public void refundSuccess(UserEntity userByWxId, String date, String money, String url, String content, Long cashId) {
        Messages messageInfo = new Messages();
        messageInfo.setUserId(userByWxId.getUserId());
        messageInfo.setUserName(userByWxId.getUserName());
        messageInfo.setTitle("【提现失败提醒】");
        messageInfo.setContent("【拒绝退款】：" + content);
        messageInfo.setType(2);
        messageInfo.setIsRead(0);
        messageInfo.setCreateTime(LocalDateTime.now());
        messageInfo.setDataId(cashId);
        messageInfoDao.insert(messageInfo);
        if (userByWxId.getClientid() != null) {
            userService.pushToSingle("提现失败提醒", content, userByWxId.getClientid());
        }
//        CommonInfo three = commonInfoService.findOne(77);
//        String apkey = "";
//        if (three != null) {
//            apkey = three.getValue();
//        }
//        if (StringUtils.isNotBlank(userByWxId.getOpenId())) {
//            LinkedHashMap<String, TemplateMessageItem> data = new LinkedHashMap<>();
//            data.put("first", new TemplateMessageItem("您好，您发起的提现失败了", "#d71345"));
//            data.put("keyword1", new TemplateMessageItem(money + " 元", "#d71345"));
//            data.put("keyword2", new TemplateMessageItem(date, "#d71345"));
//            data.put("keyword3", new TemplateMessageItem(content, "#d71345"));
//            data.put("remark", new TemplateMessageItem("请您按照失败原因修改相关信息后，重新提现！", null));
//            sendWxMessage(apkey, data, userByWxId.getOpenId(), url);
//        }

    }

    @Override
    public Double selectCashOutSum(Long userId, Date startTime, Date endTime) {
        return cashOutMapper.selectCashOutSum(userId, startTime, endTime);
    }

    @Override
    public Double sumMoney(String time, Integer flag) {
        return cashOutMapper.sumMoney(time, flag);
    }

    @Override
    public Integer countMoney(String time, Integer flag) {
        return cashOutMapper.countMoney(time, flag);
    }

    @Override
    public Integer stayMoney(String time, Integer flag) {
        return cashOutMapper.stayMoney(time, flag);
    }

    @Override
    public void updateMayMoney(int i, Long userId, Double money) {
        cashOutMapper.updateMayMoney(i, userId, money);
    }


    @Override
    public List<CashOut> selectCashOutLimit3() {
        return cashOutMapper.selectCashOutLimit3();
    }

    private void sendWxMessage(String templateId, LinkedHashMap<String, TemplateMessageItem> data, String openid, String url) {
        TemplateMessage templateMessage = new TemplateMessage();
        templateMessage.setTouser(openid);
        templateMessage.setTemplate_id(templateId);
        templateMessage.setData(data);
        templateMessage.setUrl(url);
        TemplateMessageResult templateMessageResult = MessageAPI.messageTemplateSend(getWxToken(), templateMessage);
        if (templateMessageResult.isSuccess()) {
            new SendResult();
        } else {
            new SendResult();
        }
    }

    private String getWxToken() {
        try {
            //微信appid
            SysConfigEntity one = sysConfigDao.queryByKey("sys_wechat_h5_appid");
            return TokenManager.getToken(one.getParamValue());
        } catch (Exception e) {
            throw new RuntimeException("GET_ACCESS_TOKEN_FAIL");
        }
    }


    @Override
    @Transactional
    public Result cashMoney(Long userId, BigDecimal money, Integer classify, Integer type) {
        UserEntity userEntity = userMapper.selectById(userId);
        if (userEntity == null) {
            return Result.failed("当前用户不存在，请重新登录！");
        }
        UserWallet userWallet = userWalletMapper.selectOne(new LambdaQueryWrapper<UserWallet>()
                .eq(UserWallet::getUserId, userId));
        if (userWallet == null) {
            return Result.failed("当前用户钱包不存在，请联系管理员检查！");
        }
        if (classify == null) {
            classify = 1;
        }
        // 公共金额配置字段
        BigDecimal balance = BigDecimal.ZERO;
        SysConfigEntity one = sysConfigDao.queryByKey("minimum_withdrawal");
        if (one != null && money.compareTo(new BigDecimal(one.getParamValue())) < 0) {
            return Result.failed("输入金额不满足最低提现金额，请重新输入！");
        }
        // 用户提现
        if (type == 1) {
            //查询账户的余额
            if (userWallet.getAmount().compareTo(money) < 0) {
                return Result.failed("金额不足，请输入正确的金额！");
            }
            balance = userWallet.getAmount();
            // 商户提现
        } else {
            if (userWallet.getShopAmount().compareTo(money) < 0) {
                return Result.failed("金额不足，请输入正确的金额！");
            }
            balance = userWallet.getShopAmount();
        }


        //最高提现金额
        SysConfigEntity one2 = sysConfigDao.queryByKey("maximum_withdrawal");
        if (one2 != null && money.compareTo(new BigDecimal(one2.getParamValue())) > 0) {
            return Result.failed(-100, "输入金额过大，不能大于" + one2.getParamValue() + "，请重新输入！");
        }

        if (classify == 2 || classify == 3) {
            String value = sysConfigDao.queryByKey("wx_withdrawal_method").getParamValue();
            if ("2".equals(value)) {
                if (StringUtils.isEmpty(userEntity.getWxImg())) {
                    return Result.failed("请绑定微信提现收款码！");
                }
            }
        }

        SysConfigEntity one3 = sysConfigDao.queryByKey("withdrawal_fee");
        //根据当前提现的金额获取手续费
        BigDecimal rate = money.multiply(new BigDecimal(one3.getParamValue()));
        UserWalletTransaction userMoneyDetails = new UserWalletTransaction();
        //扣除金额
        BigDecimal deductMoney;

        //用户余额减去提现的金额和手续费是否大于0
        if (balance.subtract(money).subtract(rate).compareTo(BigDecimal.ZERO) >= 0) {
            deductMoney = rate.add(money);
        } else {
            //减去提现的费用
            money = money.subtract(rate);
            deductMoney = money.add(rate);
        }
        if (type == 1) {
            userWallet.setAmount(userWallet.getAmount().subtract(deductMoney));
            userWalletMapper.updateById(userWallet);
        } else {
            userWallet.setShopAmount(userWallet.getShopAmount().subtract(deductMoney));
            userWalletMapper.updateById(userWallet);
        }
        userMoneyDetails.setTransactionType(8);
        userMoneyDetails.setUserId(userId);
        userMoneyDetails.setTitle("提现：" + money);
        if (type == 1) {
            userMoneyDetails.setType(1);
        } else {
            userMoneyDetails.setType(2);
        }
        userMoneyDetails.setAmount(deductMoney);
        userMoneyDetails.setCreateTime(LocalDateTime.now());
        userMoneyDetails.setDirection(2);
        userMoneyDetails.setBizType(10);
        userMoneyDetails.setStatus(1);
        CashOut cashOut = new CashOut();
        cashOut.setState(0);
        cashOut.setClassify(classify);
        if (classify == 2 || classify == 3) {
            cashOut.setWxImg(userEntity.getWxImg());
            userMoneyDetails.setDescription("微信提现：" + money + "，扣除收益：" + deductMoney + "，手续费：" + rate);
        } else {
            userMoneyDetails.setDescription("支付宝提现：" + money + "，扣除收益：" + deductMoney + "，手续费：" + rate);
        }
        cashOut.setZhifubao(userEntity.getZhiFuBao());
        cashOut.setZhifubaoName(userEntity.getZhiFuBaoName());
        cashOut.setMoney(money.toString());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        cashOut.setCreateAt(sdf.format(new Date()));
        cashOut.setUserId(userEntity.getUserId());
        cashOut.setRate(rate.doubleValue());
        cashOut.setOrderNumber(String.valueOf(System.currentTimeMillis()));
        cashOut.setType(type);
        baseMapper.insert(cashOut);
        userMoneyDetails.setBizId(cashOut.getId());
        userWalletTransactionMapper.insert(userMoneyDetails);
        //扣除金额直接在数据库进行操作
        return Result.success("提现成功，将在三个工作日内到账，请耐心等待！");
    }

    @Override
    public IPage<CashOut> selectAdminHelpProfit(Integer page, Integer limit, String startTime, String endTime, CashOut cashOut) {
        Page<CashOut> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        if(cashOut.getShopId() != null){
            CarShop shop = carShopMapper.selectById(cashOut.getShopId());
            if (shop != null){
                cashOut.setUserId(shop.getUserId());
            }
        }
        return baseMapper.selectAdminHelpProfit(pages, startTime, endTime, cashOut);
    }

    @Override
    public Integer weiXinXCXMoney(String time, Integer flag) {
        return baseMapper.weiXinXCXMoney(time, flag);
    }

    @Override
    public BigDecimal zfbMoney(String time, Integer flag) {
        return baseMapper.zfbMoney(time, flag);
    }

    @Override
    public BigDecimal daiTXMoney(String time, Integer flag) {
        return baseMapper.daiTXMoney(time, flag);
    }

    @Override
    public BigDecimal weiXinMoney(String time, Integer flag) {
        return baseMapper.weiXinMoney(time, flag);
    }

    @Override
    public BigDecimal yiTXMoney(String time, Integer flag) {
        return baseMapper.yiTXMoney(time, flag);
    }

    @Override
    public BigDecimal refuseMoney(String time, Integer flag) {
        return baseMapper.refuseMoney(time, flag);
    }

    @Override
    public Integer yiTXCount(String time, Integer flag) {
        return baseMapper.yiTXCount(time, flag);
    }

    @Override
    public Integer zfbMoneyCount(String time, Integer flag) {
        return baseMapper.zfbMoneyCount(time, flag);
    }

    @Override
    public Integer refuseMoneyCount(String time, Integer flag) {
        return baseMapper.refuseMoneyCount(time, flag);
    }

}
