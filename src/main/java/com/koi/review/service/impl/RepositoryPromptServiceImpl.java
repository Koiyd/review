package com.koi.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.koi.review.entity.po.RepositoryPrompt;
import com.koi.review.enums.NodeType;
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
    public void saveGraph(Long repositoryId, List<RepositoryPrompt> edges) {
        // 删除现有的边关系
        deleteByRepositoryId(repositoryId);

        // 保存新的边关系
        for (RepositoryPrompt edge : edges) {
            edge.setRepositoryId(repositoryId);
            edge.setEnabled(true);
            save(edge);
        }
    }

    @Override
    public List<RepositoryPrompt> getByRepositoryId(Long repositoryId) {
        return list(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId)
                .orderByAsc(RepositoryPrompt::getNodeType)
                .orderByAsc(RepositoryPrompt::getId));
    }

    @Override
    public List<RepositoryPrompt> getEntryNodes(Long repositoryId) {
        return list(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId)
                .eq(RepositoryPrompt::getNodeType, NodeType.ENTRY.getCode())
                .eq(RepositoryPrompt::getEnabled, true));
    }

    @Override
    public List<RepositoryPrompt> getNextNodes(Long repositoryId, Long promptId) {
        return list(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId)
                .eq(RepositoryPrompt::getFromPromptId, promptId)
                .isNotNull(RepositoryPrompt::getToPromptId)
                .eq(RepositoryPrompt::getEnabled, true));
    }

    @Override
    public List<RepositoryPrompt> getPrevNodes(Long repositoryId, Long promptId) {
        return list(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId)
                .eq(RepositoryPrompt::getToPromptId, promptId)
                .eq(RepositoryPrompt::getEnabled, true));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteByRepositoryId(Long repositoryId) {
        remove(new LambdaQueryWrapper<RepositoryPrompt>()
                .eq(RepositoryPrompt::getRepositoryId, repositoryId));
    }

    @Override
    public boolean existsByPromptId(Long promptId) {
        return count(new LambdaQueryWrapper<RepositoryPrompt>()
                .and(wrapper -> wrapper
                        .eq(RepositoryPrompt::getFromPromptId, promptId)
                        .or()
                        .eq(RepositoryPrompt::getToPromptId, promptId))) > 0;
    }
}
