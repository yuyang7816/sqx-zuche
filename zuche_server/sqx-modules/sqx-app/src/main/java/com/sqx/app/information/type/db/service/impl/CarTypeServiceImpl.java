package com.sqx.app.information.type.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.information.type.db.mapper.CarTypeMapper;
import com.sqx.app.information.type.db.service.ICarTypeService;
import com.sqx.app.information.type.domain.CarType;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【car_type(车辆种类)】的数据库操作Service实现
* @createDate 2024-09-13 11:32:40
*/
@Service
public class CarTypeServiceImpl extends ServiceImpl<CarTypeMapper, CarType>
    implements ICarTypeService {

}




