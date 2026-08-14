package com.cjmall.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.admin.entity.Role;
import com.cjmall.admin.mapper.RoleMapper;
import com.cjmall.admin.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 角色
 *
 * @author cj180
 * @since 2024-05-14
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<Role> page = this.page(
                new Query<Role>().getPage(params),
                new QueryWrapper<Role>()
        );
        return new PageUtil(page);
    }

}
