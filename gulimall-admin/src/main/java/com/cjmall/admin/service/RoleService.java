package com.cjmall.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.admin.entity.Role;
import com.cjmall.commonutils.utils.PageUtil;

import java.util.Map;

/**
 * 角色
 *
 * @author cj180
 * @since 2024-05-14
 */
public interface RoleService extends IService<Role> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
