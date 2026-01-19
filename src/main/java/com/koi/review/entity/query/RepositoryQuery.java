package com.koi.review.entity.query;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Git 仓库分页查询 Query
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RepositoryQuery extends PageQuery {

    /**
     * 仓库名称（模糊查询）
     */
    private String name;

    /**
     * Git 平台：gitlab/github/gitee
     */
    private String platform;
}
