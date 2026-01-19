package com.koi.review.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Prompt 模板新增 DTO
 */
@Data
public class PromptTemplateSaveDTO {

    @NotBlank(message = "模板名称不能为空")
    private String name;

    @NotBlank(message = "模板类型不能为空")
    private String type;

    @NotBlank(message = "Prompt内容不能为空")
    private String content;

    private String description;

    private String language;
}
