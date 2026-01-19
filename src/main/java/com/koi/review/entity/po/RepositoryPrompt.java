package com.koi.review.entity.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 仓库-Prompt 关联实体（边关系）
 */
@Data
@TableName("repository_prompt")
public class RepositoryPrompt {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 仓库ID
     */
    private Long repositoryId;

    /**
     * 当前模板ID（prompt_template.id）
     */
    private Long fromPromptId;

    /**
     * 后置模板ID（prompt_template.id），NULL表示结束节点
     */
    private Long toPromptId;

    /**
     * 节点类型：0-入口, 1-中间, 2-结束
     */
    private Integer nodeType;

    /**
     * 是否启用
     */
    private Boolean enabled;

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
