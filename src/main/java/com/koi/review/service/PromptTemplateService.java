package com.koi.review.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.koi.review.entity.PromptTemplate;

import java.util.List;

/**
 * Prompt 模板 Service
 */
public interface PromptTemplateService extends IService<PromptTemplate> {

    /**
     * 分页查询
     */
    Page<PromptTemplate> page(Integer current, Integer size, String name, String type);

    /**
     * 根据类型获取模板列表
     */
    List<PromptTemplate> getByType(String type);

    /**
     * 获取仓库绑定的 Prompt 列表（按优先级排序）
     */
    List<PromptTemplate> getByRepositoryId(Long repositoryId);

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
