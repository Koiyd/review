package com.koi.review.entity.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 审查记录实体
 */
@Data
@TableName("review_record")
public class ReviewRecord {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 仓库ID
     */
    private Long repositoryId;

    /**
     * MR/PR ID
     */
    private String mrId;

    /**
     * MR IID（GitLab 特有）
     */
    private String mrIid;

    /**
     * MR 标题
     */
    private String mrTitle;

    /**
     * MR URL
     */
    private String mrUrl;

    /**
     * 源分支
     */
    private String sourceBranch;

    /**
     * 目标分支
     */
    private String targetBranch;

    /**
     * 作者名称
     */
    private String authorName;

    /**
     * 作者邮箱
     */
    private String authorEmail;

    /**
     * 状态：0-待处理, 1-审查中, 2-已完成, 3-失败
     */
    private Integer status;

    /**
     * 使用的 AI 模型配置ID
     */
    private Long aiModelId;

    /**
     * 代码差异内容
     */
    private String diffContent;

    /**
     * 审查结果
     */
    private String reviewResult;

    /**
     * 错误信息
     */
    private String errorMessage;

    /**
     * 重试次数
     */
    private Integer retryCount;

    /**
     * 评论是否已发送
     */
    private Boolean commentPosted;

    /**
     * 邮件是否已发送
     */
    private Boolean emailSent;

    /**
     * 逻辑删除：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 开始审查时间
     */
    private LocalDateTime startTime;

    /**
     * 完成时间
     */
    private LocalDateTime completeTime;
}
