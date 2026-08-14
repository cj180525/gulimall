package com.cjmall.ware.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.ware.entity.WareInfo;

import java.util.Map;

/**
 * 仓库信息
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface WareInfoService extends IService<WareInfo> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
