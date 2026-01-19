package com.koi.review.entity.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Git 仓库实体
 */
@Data
@TableName("repository")
public class Repository {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 仓库名称
     */
    private String name;

    /**
     * 完整仓库路径，如：owner/repo
     */
    private String fullName;

    /**
     * 仓库 Git URL
     */
    private String gitUrl;

    /**
     * Git 平台：gitlab/github/gitee
     */
    private String platform;

    /**
     * 访问令牌（加密存储）
     */
    private String accessToken;

    /**
     * Webhook 密钥
     */
    private String webhookSecret;

    /**
     * 平台 API 基础URL（自托管时使用）
     */
    private String apiBaseUrl;

    /**
     * 使用的 AI 模型配置ID
     */
    private Long aiModelId;

    /**
     * 是否启用审查
     */
    private Boolean enabled;

    /**
     * 逻辑删除：0-未删除，1-已删除
     */
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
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
}
