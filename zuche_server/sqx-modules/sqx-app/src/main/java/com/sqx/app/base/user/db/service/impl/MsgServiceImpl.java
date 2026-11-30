package com.sqx.app.base.user.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.base.user.db.mapper.MsgMapper;
import com.sqx.app.base.user.db.service.MsgService;
import com.sqx.app.base.user.domain.entity.Msg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service("MsgService")
public class MsgServiceImpl extends ServiceImpl<MsgMapper, Msg> implements MsgService {

	@Autowired
	private MsgMapper msgMapper;

	@Override
	public Msg findByPhone(String phone){
		return msgMapper.findByPhone(phone);
	}

	@Override
	public Msg findByPhoneAndCode(String phone, String msg){
		return msgMapper.findByPhoneAndCode(phone,msg);
	}



}
