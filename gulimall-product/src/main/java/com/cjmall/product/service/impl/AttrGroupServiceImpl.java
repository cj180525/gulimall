package com.cjmall.product.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.commonutils.rest.Query;
import com.cjmall.product.entity.AttrGroup;
import com.cjmall.product.mapper.AttrGroupMapper;
import com.cjmall.product.service.AttrGroupService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 属性分组
 *
 * @author cj180
 * @since 2024-04-09
 */
@Service
public class AttrGroupServiceImpl extends ServiceImpl<AttrGroupMapper, AttrGroup> implements AttrGroupService {

    @Override
    public PageUtil queryPage(Map<String, Object> params) {
        IPage<AttrGroup> page = this.page(
                new Query<AttrGroup>().getPage(params),
                new QueryWrapper<>()
        );
        return new PageUtil(page);
    }

    @Override
    public PageUtil queryPage(Map<String, Object> params, Long attrGroupId) {
        String key = (String) params.get("key");
        QueryWrapper<AttrGroup> wrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(key)) {
            wrapper.and( obj -> obj.eq("attr_group_id", key).or().eq("attr_group_name", key));
        }
        if (attrGroupId != 0) {
            wrapper.eq("catelog_id", attrGroupId);
        }
        IPage<AttrGroup> page = this.page(new Query<AttrGroup>().getPage(params), wrapper);
        return new PageUtil(page);
    }

}
