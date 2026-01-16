package com.koi.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.koi.review.entity.RepositoryPrompt;
import com.koi.review.mapper.RepositoryPromptMapper;
import com.koi.review.service.RepositoryPromptService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 仓库-Prompt 关联 Service 实现
 */
@Service
public class RepositoryPromptServiceImpl extends ServiceImpl<RepositoryPromptMapper, RepositoryPrompt>
        implements RepositoryPromptService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void bindPrompts(Long repositoryId, List<Long> promptTemplateIds) {
        // 删除现有绑定
        remove(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId));

        // 创建新绑定
        for (int i = 0; i < promptTemplateIds.size(); i++) {
            RepositoryPrompt rp = new RepositoryPrompt();
            rp.setRepositoryId(repositoryId);
            rp.setPromptTemplateId(promptTemplateIds.get(i));
            rp.setPriority(i);
            rp.setEnabled(true);
            save(rp);
        }
    }

    @Override
    public void unbindPrompt(Long repositoryId, Long promptTemplateId) {
        remove(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId)
                .eq(RepositoryPrompt::getPromptTemplateId, promptTemplateId));
    }

    @Override
    public List<RepositoryPrompt> getByRepositoryId(Long repositoryId) {
        return list(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId)
                .orderByAsc(RepositoryPrompt::getPriority));
    }
}
