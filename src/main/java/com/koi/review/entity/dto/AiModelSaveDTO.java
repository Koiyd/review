package com.koi.review.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

/**
 * AI 模型新增 DTO
 */
@Data
public class AiModelSaveDTO {

    @NotBlank(message = "配置名称不能为空")
    private String name;

    @NotBlank(message = "服务提供商不能为空")
    private String provider;

    @NotBlank(message = "模型名称不能为空")
    private String modelName;

    private String apiKey;

    @NotBlank(message = "路径不能为空")
    private String baseUrl;

    private Integer maxTokens;

    private Integer temperature;

    private Boolean isDefault;
}
