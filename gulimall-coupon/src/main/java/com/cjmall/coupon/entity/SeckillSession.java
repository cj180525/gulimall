package com.cjmall.coupon.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 秒杀活动场次
 *
 * @author cj180
 * @since 2024-04-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_seckill_session")
public class SeckillSession implements Serializable {

    /**
     * id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 场次名称
     */
    private String name;
    /**
     * 每日开始时间
     */
    private LocalDateTime startTime;
    /**
     * 每日结束时间
     */
    private LocalDateTime endTime;
    /**
     * 启用状态
     */
    private Boolean status;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}