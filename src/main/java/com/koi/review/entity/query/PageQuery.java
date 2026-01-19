package com.koi.review.entity.query;

import lombok.Data;

/**
 * 分页查询基类
 */
@Data
public class PageQuery {

    /**
     * 当前页码
     */
    private Integer current = 1;

    /**
     * 每页大小
     */
    private Integer size = 10;
}
