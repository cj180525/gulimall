package com.cjmall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.product.entity.SpuImages;

import java.util.Map;

/**
 * spu图片
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface SpuImagesService extends IService<SpuImages> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
