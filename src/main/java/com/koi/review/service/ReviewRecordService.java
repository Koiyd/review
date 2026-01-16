package com.koi.review.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.koi.review.entity.ReviewRecord;

/**
 * 审查记录 Service
 */
public interface ReviewRecordService extends IService<ReviewRecord> {

    /**
     * 分页查询
     */
    Page<ReviewRecord> page(Integer current, Integer size, Long repositoryId, Integer status);

    /**
     * 创建审查记录
     */
    ReviewRecord createReviewRecord(Long repositoryId, String mrId, String mrIid, String mrTitle,
            String mrUrl, String sourceBranch, String targetBranch,
            String authorName, String authorEmail);

    /**
     * 更新审查状态
     */
    void updateStatus(Long id, Integer status, String reviewResult, String errorMessage);

    /**
     * 标记评论已发送
     */
    void markCommentPosted(Long id);

    /**
     * 标记邮件已发送
     */
    void markEmailSent(Long id);
}
