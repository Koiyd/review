package com.koi.review.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Git 仓库新增 DTO
 */
@Data
public class RepositorySaveDTO {

    @NotBlank(message = "仓库名称不能为空")
    private String name;

    @NotBlank(message = "完整仓库路径不能为空")
    private String fullName;

    @NotBlank(message = "Git URL不能为空")
    private String gitUrl;

    @NotBlank(message = "Git平台不能为空")
    private String platform;

    private String accessToken;

    private String webhookSecret;

    private String apiBaseUrl;

    private Long aiModelId;

    private Boolean enabled;
}
