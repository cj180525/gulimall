package com.cjmall.ware.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.ware.entity.WareOrderTaskDetail;

import java.util.Map;

/**
 * 库存工作单
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface WareOrderTaskDetailService extends IService<WareOrderTaskDetail> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
