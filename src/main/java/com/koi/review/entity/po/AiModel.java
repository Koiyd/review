package com.koi.review.entity.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * AI 模型配置实体
 */
@Data
@TableName("ai_model")
public class AiModel {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 配置名称，如：OpenAI-GPT4
     */
    private String name;

    /**
     * 服务提供商：openai/azure/ollama/deepseek/custom
     */
    private String provider;

    /**
     * 模型名称，如：gpt-4o, deepseek-chat
     */
    private String modelName;

    /**
     * API Key（加密存储）
     */
    private String apiKey;

    /**
     * API 基础URL，用于自定义端点
     */
    private String baseUrl;

    /**
     * 最大 token 数
     */
    private Integer maxTokens;

    /**
     * 温度参数
     */
    private BigDecimal temperature;

    /**
     * 是否为默认配置
     */
    private Boolean isDefault;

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
