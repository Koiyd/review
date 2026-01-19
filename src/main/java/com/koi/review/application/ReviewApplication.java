package com.koi.review.application;

import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.ReviewRecordQuery;
import com.koi.review.entity.vo.ReviewRecordVO;

/**
 * 审查记录应用服务
 */
public interface ReviewApplication {

    /**
     * 分页查询
     */
    PageDTO<ReviewRecordVO> page(ReviewRecordQuery query);

    /**
     * 获取详情
     */
    ReviewRecordVO getById(Long id);

    /**
     * 删除
     */
    Boolean delete(Long id);
}
