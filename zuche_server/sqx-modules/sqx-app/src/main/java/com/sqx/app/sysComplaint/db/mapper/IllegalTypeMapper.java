package com.sqx.app.sysComplaint.db.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.app.sysComplaint.domain.entity.IllegalType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface IllegalTypeMapper extends BaseMapper<IllegalType> {
    IPage<IllegalType> selectPageByLanguageType(Page<IllegalType> pages,
                                                @Param("illegalType") IllegalType illegalType);

}
