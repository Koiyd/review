package com.koi.review.service;

/**
 * 代码审查核心 Service
 */
public interface ReviewService {

    /**
     * 执行代码审查
     */
    void executeReview(Long reviewRecordId);
}
