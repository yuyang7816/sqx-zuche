package com.sqx.app.information.model.db.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.app.information.model.db.mapper.CarModelMapper;
import com.sqx.app.information.model.db.service.ICarModelService;
import com.sqx.app.information.model.domain.CarModel;
import org.springframework.stereotype.Service;

/**
* @author Administrator
* @description 针对表【car_model(车辆型号)】的数据库操作Service实现
* @createDate 2024-09-11 17:35:38
*/
@Service
public class CarModelServiceImpl extends ServiceImpl<CarModelMapper, CarModel>
    implements ICarModelService {

}




