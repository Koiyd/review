package com.koi.review.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 审查记录 VO
 */
@Data
public class ReviewRecordVO {

    private Long id;

    private Long repositoryId;

    /**
     * 关联的仓库
     */
    private RepositoryVO repository;

    private String mrId;

    private String mrIid;

    private String mrTitle;

    private String mrUrl;

    private String sourceBranch;

    private String targetBranch;

    private String authorName;

    private String authorEmail;

    private Integer status;

    /**
     * 状态描述
     */
    private String statusDesc;

    private Long aiModelId;

    /**
     * 关联的 AI 模型
     */
    private AiModelVO aiModel;

    private String diffContent;

    private String reviewResult;

    private String errorMessage;

    private Integer retryCount;

    private Boolean commentPosted;

    private Boolean emailSent;

    private LocalDateTime createTime;

    private LocalDateTime startTime;

    private LocalDateTime completeTime;
}
