package com.koi.review.entity.query;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审查记录分页查询 Query
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ReviewRecordQuery extends PageQuery {

    /**
     * 仓库ID
     */
    private Long repositoryId;

    /**
     * 状态：0-待处理, 1-审查中, 2-已完成, 3-失败
     */
    private Integer status;
}
