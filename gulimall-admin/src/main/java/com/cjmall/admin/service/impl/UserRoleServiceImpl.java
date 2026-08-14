package com.cjmall.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.admin.entity.UserRole;
import com.cjmall.admin.mapper.UserRoleMapper;
import com.cjmall.admin.service.UserRoleService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 用户与角色对应关系
 *
 * @author cj180
 * @since 2024-05-14
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<UserRole> page = this.page(
                new Query<UserRole>().getPage(params),
                new QueryWrapper<UserRole>()
        );
        return new PageUtil(page);
    }

}
