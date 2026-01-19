package com.koi.review.entity.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * AI 模型修改 DTO
 */
@Data
public class AiModelUpdateDTO {

    private String name;

    private String provider;

    private String modelName;

    private String apiKey;

    private String baseUrl;

    private Integer maxTokens;

    private Integer temperature;

    private Boolean isDefault;
}
