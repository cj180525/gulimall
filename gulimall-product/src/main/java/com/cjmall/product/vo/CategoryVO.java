package com.cjmall.product.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @description TODO
 * @author cj180
 * @date 2024年4月12日 10:03
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryVO {

    private Long catId;

    private String name;

    private Long parentCid;

    private Integer catLevel;

    private Byte showStatus;

    private Integer sort;

    private String icon;

    private String productUnit;

    private Integer productCount;

    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<CategoryVO> children;

}
