package com.koi.review.entity.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Prompt 模板实体
 */
@Data
@TableName("prompt_template")
public class PromptTemplate {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 模板名称
     */
    private String name;

    /**
     * 模板类型：security/performance/style/bug/custom
     */
    private String type;

    /**
     * Prompt 内容
     */
    private String content;

    /**
     * 模板描述
     */
    private String description;

    /**
     * 适用语言，NULL 表示通用
     */
    private String language;

    /**
     * 是否为系统预置模板
     */
    private Boolean isSystem;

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
