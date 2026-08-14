package com.cjmall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cjmall.commonutils.utils.PageUtil;
import com.cjmall.member.entity.MemberReceiveAddress;

import java.util.Map;

/**
 * 会员收货地址
 *
 * @author cj180
 * @since 2024-04-09
 */
public interface MemberReceiveAddressService extends IService<MemberReceiveAddress> {

    /**
     * 分页查询
     */
    PageUtil queryPage(Map<String, Object> params);

}
