package com.koi.review.entity.query;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * AI 模型分页查询 Query
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AiModelQuery extends PageQuery {

    /**
     * 配置名称（模糊查询）
     */
    private String name;

    /**
     * 服务提供商
     */
    private String provider;
}
