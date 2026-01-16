package com.koi.review.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.koi.review.entity.RepositoryPrompt;

import java.util.List;

/**
 * 仓库-Prompt 关联 Service
 */
public interface RepositoryPromptService extends IService<RepositoryPrompt> {

    /**
     * 绑定 Prompt 到仓库
     */
    void bindPrompts(Long repositoryId, List<Long> promptTemplateIds);

    /**
     * 解绑 Prompt
     */
    void unbindPrompt(Long repositoryId, Long promptTemplateId);

    /**
     * 获取仓库的 Prompt 绑定列表
     */
    List<RepositoryPrompt> getByRepositoryId(Long repositoryId);
}
