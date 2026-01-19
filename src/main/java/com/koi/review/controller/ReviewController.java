package com.koi.review.controller;

import com.koi.review.application.ReviewApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.ReviewRecordQuery;
import com.koi.review.entity.vo.ReviewRecordVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 审查记录 Controller
 */
@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewApplication reviewApplication;

    /**
     * 分页查询
     */
    @GetMapping
    public PageDTO<ReviewRecordVO> page(ReviewRecordQuery query) {
        return reviewApplication.page(query);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public ReviewRecordVO getById(@PathVariable Long id) {
        return reviewApplication.getById(id);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return reviewApplication.delete(id);
    }
}
