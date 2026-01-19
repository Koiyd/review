package com.koi.review.entity.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * 仓库 Prompt 依赖图保存 DTO
 */
@Data
public class PromptGraphSaveDTO {

    /**
     * 仓库ID
     */
    @NotNull(message = "仓库ID不能为空")
    private Long repositoryId;

    /**
     * 边关系列表
     */
    @NotEmpty(message = "边关系列表不能为空")
    @Valid
    private List<PromptEdgeDTO> edges;
}
