package com.koi.review.entity.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 仓库-Prompt 绑定 DTO
 */
@Data
public class RepositoryPromptBindDTO {

    @NotNull(message = "仓库ID不能为空")
    private Long repositoryId;

    @NotEmpty(message = "Prompt模板ID列表不能为空")
    private List<Long> promptTemplateIds;
}
