package com.koi.review.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.koi.review.entity.query.PromptTemplateQuery;
import com.koi.review.entity.po.PromptTemplate;

import java.util.List;

/**
 * Prompt 模板 Service
 */
public interface PromptTemplateService extends IService<PromptTemplate> {

    /**
     * 分页查询
     */
    Page<PromptTemplate> page(PromptTemplateQuery query);

    /**
     * 根据类型获取模板列表
     */
    List<PromptTemplate> getByType(String type);

    /**
     * 新增模板（返回 ID）
     */
    Long saveTemplate(PromptTemplate promptTemplate);

    /**
     * 修改模板（系统模板不允许修改）
     */
    boolean updateTemplate(PromptTemplate promptTemplate);

    /**
     * 删除模板（系统模板不允许删除）
     */
    boolean deleteTemplate(Long id);
}
