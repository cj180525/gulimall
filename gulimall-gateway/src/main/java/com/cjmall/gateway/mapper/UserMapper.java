package com.cjmall.gateway.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cjmall.gateway.entity.User;
import com.cjmall.gateway.entity.UserDTO;
import org.apache.ibatis.annotations.Param;

/**
 * 系统用户
 *
 * @author cj180
 * @since 2024-05-13
 */
public interface UserMapper extends BaseMapper<User> {

    UserDTO selectUserAndRoleByUsername(@Param("username") String username);

}
