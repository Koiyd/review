package com.koi.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.koi.review.entity.PromptTemplate;
import com.koi.review.entity.RepositoryPrompt;
import com.koi.review.mapper.PromptTemplateMapper;
import com.koi.review.mapper.RepositoryPromptMapper;
import com.koi.review.service.PromptTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * Prompt 模板 Service 实现
 */
@Service
@RequiredArgsConstructor
public class PromptTemplateServiceImpl extends ServiceImpl<PromptTemplateMapper, PromptTemplate>
        implements PromptTemplateService {

    private final RepositoryPromptMapper repositoryPromptMapper;

    @Override
    public Page<PromptTemplate> page(Integer current, Integer size, String name, String type) {
        return page(new Page<>(current, size),
                new LambdaQueryWrapper<PromptTemplate>()
                        .like(name != null, PromptTemplate::getName, name)
                        .eq(type != null, PromptTemplate::getType, type)
                        .orderByAsc(PromptTemplate::getIsSystem)
                        .orderByDesc(PromptTemplate::getCreateTime));
    }

    @Override
    public List<PromptTemplate> getByType(String type) {
        return list(new LambdaQueryWrapper<PromptTemplate>()
                .eq(PromptTemplate::getType, type));
    }

    @Override
    public List<PromptTemplate> getByRepositoryId(Long repositoryId) {
        // 查询仓库绑定的 Prompt 关联（按优先级排序）
        List<RepositoryPrompt> repositoryPrompts = repositoryPromptMapper.selectList(
                new LambdaQueryWrapper<RepositoryPrompt>()
                        .eq(RepositoryPrompt::getRepositoryId, repositoryId)
                        .eq(RepositoryPrompt::getEnabled, true)
                        .orderByAsc(RepositoryPrompt::getPriority));

        if (repositoryPrompts.isEmpty()) {
            return Collections.emptyList();
        }

        // 获取对应的 Prompt 模板
        List<Long> promptIds = repositoryPrompts.stream()
                .map(RepositoryPrompt::getPromptTemplateId)
                .toList();

        return listByIds(promptIds);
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
