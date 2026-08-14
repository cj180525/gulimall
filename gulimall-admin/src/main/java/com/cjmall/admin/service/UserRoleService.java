package com.cjmall.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.admin.entity.UserRole;

import java.util.Map;

/**
 * 用户与角色对应关系
 *
 * @author cj180
 * @since 2024-05-14
 */
public interface UserRoleService extends IService<UserRole> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
