package com.cjmall.utiles.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description ES存储数据结构体
 * @author cj180
 * @date 2024年4月30日 10:50
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EsDto {

    private String id;

    private String docId;

    private String kgId;

    private String content;

    private String type;
}