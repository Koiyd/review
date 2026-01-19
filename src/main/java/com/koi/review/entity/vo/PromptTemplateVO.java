package com.koi.review.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * Prompt 模板 VO
 */
@Data
public class PromptTemplateVO {

    private Long id;

    private String name;

    private String type;

    private String content;

    private String description;

    private String language;

    private Boolean isSystem;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}
