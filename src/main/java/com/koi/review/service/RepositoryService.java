package com.koi.review.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.koi.review.entity.query.RepositoryQuery;
import com.koi.review.entity.po.Repository;

/**
 * Git 仓库 Service
 */
public interface RepositoryService extends IService<Repository> {

    /**
     * 分页查询
     */
    Page<Repository> page(RepositoryQuery query);

    /**
     * 根据平台和仓库全名获取仓库
     */
    Repository getByPlatformAndFullName(String platform, String fullName);

    /**
     * 新增（返回 ID）
     */
    Long saveRepository(Repository repository);

    /**
     * 切换启用/禁用状态
     */
    boolean toggle(Long id);

    /**
     * 检查是否存在使用指定AI模型的仓库
     */
    boolean existsByAiModelId(Long aiModelId);
}
