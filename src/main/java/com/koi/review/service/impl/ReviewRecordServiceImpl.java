package com.koi.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.koi.review.entity.query.ReviewRecordQuery;
import com.koi.review.entity.po.ReviewRecord;
import com.koi.review.enums.ReviewStatus;
import com.koi.review.mapper.ReviewRecordMapper;
import com.koi.review.service.ReviewRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 审查记录 Service 实现
 */
@Service
public class ReviewRecordServiceImpl extends ServiceImpl<ReviewRecordMapper, ReviewRecord>
        implements ReviewRecordService {

    @Override
    public Page<ReviewRecord> page(ReviewRecordQuery query) {
        return page(new Page<>(query.getCurrent(), query.getSize()),
                new LambdaQueryWrapper<ReviewRecord>()
                        .eq(query.getRepositoryId() != null, ReviewRecord::getRepositoryId, query.getRepositoryId())
                        .eq(query.getStatus() != null, ReviewRecord::getStatus, query.getStatus())
                        .orderByDesc(ReviewRecord::getCreateTime));
    }

    @Override
    public ReviewRecord createReviewRecord(Long repositoryId, String mrId, String mrIid, String mrTitle,
            String mrUrl, String sourceBranch, String targetBranch,
            String authorName, String authorEmail) {
        ReviewRecord record = new ReviewRecord();
        record.setRepositoryId(repositoryId);
        record.setMrId(mrId);
        record.setMrIid(mrIid);
        record.setMrTitle(mrTitle);
        record.setMrUrl(mrUrl);
        record.setSourceBranch(sourceBranch);
        record.setTargetBranch(targetBranch);
        record.setAuthorName(authorName);
        record.setAuthorEmail(authorEmail);
        record.setStatus(ReviewStatus.PENDING.getCode());
        record.setRetryCount(0);
        record.setCommentPosted(false);
        record.setEmailSent(false);
        save(record);
        return record;
    }

    @Override
    public void updateStatus(Long id, Integer status, String reviewResult, String errorMessage) {
        ReviewRecord record = new ReviewRecord();
        record.setId(id);
        record.setStatus(status);
        record.setReviewResult(reviewResult);
        record.setErrorMessage(errorMessage);

        if (ReviewStatus.REVIEWING.getCode().equals(status)) {
            record.setStartTime(LocalDateTime.now());
        } else if (ReviewStatus.COMPLETED.getCode().equals(status) || ReviewStatus.FAILED.getCode().equals(status)) {
            record.setCompleteTime(LocalDateTime.now());
        }

        updateById(record);
    }

    @Override
    public void markCommentPosted(Long id) {
        ReviewRecord record = new ReviewRecord();
        record.setId(id);
        record.setCommentPosted(true);
        updateById(record);
    }

    @Override
    public void markEmailSent(Long id) {
        ReviewRecord record = new ReviewRecord();
        record.setId(id);
        record.setEmailSent(true);
        updateById(record);
    }
}
