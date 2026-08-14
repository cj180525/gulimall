package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.Category;
import com.cjmall.product.vo.CategoryVO;

import java.util.List;
import java.util.Map;

/**
 * 商品三级分类
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface CategoryService extends IService<Category> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

    List<CategoryVO> listWithTree();

    void removeMenuByIds(List<Long> list);
}
