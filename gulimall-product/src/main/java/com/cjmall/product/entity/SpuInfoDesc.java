package com.cjmall.product.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * spu信息介绍
 *
 * @author cj180
 * @since 2024-04-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("pms_spu_info_desc")
public class SpuInfoDesc implements Serializable {

    /**
     * 商品id
     */
    @TableId("spu_id")
    private Long spuId;
    /**
     * 商品介绍
     */
    private String decript;

}