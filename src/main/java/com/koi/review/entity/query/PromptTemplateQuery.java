package com.koi.review.entity.query;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Prompt 模板分页查询 Query
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PromptTemplateQuery extends PageQuery {

    /**
     * 模板名称（模糊查询）
     */
    private String name;

    /**
     * 模板类型：security/performance/style/bug/custom
     */
    private String type;
}
