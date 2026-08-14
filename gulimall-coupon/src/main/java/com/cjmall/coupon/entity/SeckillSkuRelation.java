package com.cjmall.coupon.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 秒杀活动商品关联
 *
 * @author cj180
 * @since 2024-04-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_seckill_sku_relation")
public class SeckillSkuRelation implements Serializable {

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 活动id
     */
    private Long promotionId;
    /**
     * 活动场次id
     */
    private Long promotionSessionId;
    /**
     * 商品id
     */
    private Long skuId;
    /**
     * 秒杀价格
     */
    private Long seckillPrice;
    /**
     * 秒杀总量
     */
    private Long seckillCount;
    /**
     * 每人限购数量
     */
    private Long seckillLimit;
    /**
     * 排序
     */
    private Integer seckillSort;

}