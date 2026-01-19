package com.koi.review.entity.dto;

import lombok.Data;

/**
 * Git 仓库修改 DTO
 */
@Data
public class RepositoryUpdateDTO {

    private String name;

    private String fullName;

    private String gitUrl;

    private String platform;

    private String accessToken;

    private String webhookSecret;

    private String apiBaseUrl;

    private Long aiModelId;

    private Boolean enabled;
}
