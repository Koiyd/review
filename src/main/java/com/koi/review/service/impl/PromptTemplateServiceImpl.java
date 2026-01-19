package com.koi.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.koi.review.entity.query.PromptTemplateQuery;
import com.koi.review.entity.po.PromptTemplate;
import com.koi.review.mapper.PromptTemplateMapper;
import com.koi.review.service.PromptTemplateService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Prompt 模板 Service 实现
 */
@Service
public class PromptTemplateServiceImpl extends ServiceImpl<PromptTemplateMapper, PromptTemplate>
        implements PromptTemplateService {

    @Override
    public Page<PromptTemplate> page(PromptTemplateQuery query) {
        return page(new Page<>(query.getCurrent(), query.getSize()),
                new LambdaQueryWrapper<PromptTemplate>()
                        .like(query.getName() != null, PromptTemplate::getName, query.getName())
                        .eq(query.getType() != null, PromptTemplate::getType, query.getType())
                        .orderByAsc(PromptTemplate::getIsSystem)
                        .orderByDesc(PromptTemplate::getCreateTime));
    }

    @Override
    public List<PromptTemplate> getByType(String type) {
        return list(new LambdaQueryWrapper<PromptTemplate>()
                .eq(PromptTemplate::getType, type));
    }

    @Override
    public Long saveTemplate(PromptTemplate promptTemplate) {
        promptTemplate.setIsSystem(false);
        save(promptTemplate);
        return promptTemplate.getId();
    }

    @Override
    public boolean updateTemplate(PromptTemplate promptTemplate) {
        PromptTemplate existing = getById(promptTemplate.getId());
        if (existing != null && Boolean.TRUE.equals(existing.getIsSystem())) {
            throw new RuntimeException("系统模板不允许修改");
        }
        return updateById(promptTemplate);
    }

    @Override
    public boolean deleteTemplate(Long id) {
        PromptTemplate existing = getById(id);
        if (existing != null && Boolean.TRUE.equals(existing.getIsSystem())) {
            throw new RuntimeException("系统模板不允许删除");
        }
        return removeById(id);
    }
}
