package com.koi.review.entity.dto;

import lombok.Data;

/**
 * Prompt 模板修改 DTO
 */
@Data
public class PromptTemplateUpdateDTO {

    private String name;

    private String type;

    private String content;

    private String description;

    private String language;
}
