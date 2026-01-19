package com.koi.review.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.koi.review.entity.po.RepositoryPrompt;

import java.util.List;

/**
 * 仓库-Prompt 关联 Service
 */
public interface RepositoryPromptService extends IService<RepositoryPrompt> {

    /**
     * 保存仓库的 Prompt 依赖图（边关系）
     *
     * @param repositoryId 仓库ID
     * @param edges        边关系列表
     */
    void saveGraph(Long repositoryId, List<RepositoryPrompt> edges);

    /**
     * 获取仓库的所有边关系
     */
    List<RepositoryPrompt> getByRepositoryId(Long repositoryId);

    /**
     * 获取入口节点
     */
    List<RepositoryPrompt> getEntryNodes(Long repositoryId);

    /**
     * 获取指定模板的后置节点
     *
     * @param repositoryId 仓库ID
     * @param promptId     当前模板ID
     */
    List<RepositoryPrompt> getNextNodes(Long repositoryId, Long promptId);

    /**
     * 获取指定模板的前置节点
     *
     * @param repositoryId 仓库ID
     * @param promptId     当前模板ID
     */
    List<RepositoryPrompt> getPrevNodes(Long repositoryId, Long promptId);

    /**
     * 删除仓库的所有边关系
     */
    void deleteByRepositoryId(Long repositoryId);

    /**
     * 检查是否存在使用指定模板的边关系
     */
    boolean existsByPromptId(Long promptId);
}
