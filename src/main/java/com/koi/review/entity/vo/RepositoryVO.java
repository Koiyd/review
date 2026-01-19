package com.koi.review.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Git 仓库 VO
 */
@Data
public class RepositoryVO {

    private Long id;

    private String name;

    private String fullName;

    private String gitUrl;

    private String platform;

    // 注意：不暴露 accessToken

    private String apiBaseUrl;

    private Long aiModelId;

    /**
     * 关联的 AI 模型
     */
    private AiModelVO aiModel;

    private Boolean enabled;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
