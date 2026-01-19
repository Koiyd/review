package com.koi.review.entity.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Prompt 边关系 DTO
 */
@Data
public class PromptEdgeDTO {

    /**
     * 当前模板ID
     */
    @NotNull(message = "当前模板ID不能为空")
    private Long fromPromptId;

    /**
     * 后置模板ID，NULL表示结束节点
     */
    private Long toPromptId;

    /**
     * 节点类型：0-入口, 1-中间, 2-结束
     */
    @NotNull(message = "节点类型不能为空")
    private Integer nodeType;
}
