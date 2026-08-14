package com.cjmall.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 品牌分类关联
 *
 * @author cj180
 * @since 2024-04-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("pms_category_brand_relation")
public class CategoryBrandRelation implements Serializable {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 品牌id
     */
    private Long brandId;
    /**
     * 分类id
     */
    private Long catelogId;
    private String brandName;
    private String catelogName;

}