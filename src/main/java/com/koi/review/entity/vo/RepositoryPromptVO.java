package com.koi.review.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 仓库-Prompt 边关系 VO
 */
@Data
public class RepositoryPromptVO {

    private Long id;

    private Long repositoryId;

    /**
     * 当前模板ID
     */
    private Long fromPromptId;

    /**
     * 当前模板
     */
    private PromptTemplateVO fromPrompt;

    /**
     * 后置模板ID
     */
    private Long toPromptId;

    /**
     * 后置模板
     */
    private PromptTemplateVO toPrompt;

    /**
     * 节点类型：0-入口, 1-中间, 2-结束
     */
    private Integer nodeType;

    /**
     * 节点类型描述
     */
    private String nodeTypeDesc;

    private Boolean enabled;

    private LocalDateTime createTime;
}
