package com.koi.review.entity.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * AI 模型 VO
 */
@Data
public class AiModelVO {

    private Long id;

    private String name;

    private String provider;

    private String modelName;

    // 注意：不暴露 apiKey

    private String baseUrl;

    private Integer maxTokens;

    private Integer temperature;

    private Boolean isDefault;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
