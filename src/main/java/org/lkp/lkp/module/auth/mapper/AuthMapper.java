package org.lkp.lkp.module.auth.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.lkp.lkp.module.auth.entity.AdminUser;

@Mapper
public interface AuthMapper extends BaseMapper<AdminUser> {
    AdminUser selectByUsername(String username);
}
