package com.koi.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.koi.review.entity.query.RepositoryQuery;
import com.koi.review.entity.po.Repository;
import com.koi.review.mapper.RepositoryMapper;
import com.koi.review.service.RepositoryService;
import org.springframework.stereotype.Service;

/**
 * Git 仓库 Service 实现
 */
@Service
public class RepositoryServiceImpl extends ServiceImpl<RepositoryMapper, Repository> implements RepositoryService {

    @Override
    public Page<Repository> page(RepositoryQuery query) {
        return page(new Page<>(query.getCurrent(), query.getSize()),
                new LambdaQueryWrapper<Repository>()
                        .like(query.getName() != null, Repository::getName, query.getName())
                        .eq(query.getPlatform() != null, Repository::getPlatform, query.getPlatform())
                        .orderByDesc(Repository::getCreateTime));
    }

    @Override
    public Repository getByPlatformAndFullName(String platform, String fullName) {
        return getOne(new LambdaQueryWrapper<Repository>()
                .eq(Repository::getPlatform, platform)
                .eq(Repository::getFullName, fullName)
                .eq(Repository::getEnabled, true));
    }

    @Override
    public Long saveRepository(Repository repository) {
        save(repository);
        return repository.getId();
    }

    @Override
    public boolean toggle(Long id) {
        Repository repository = getById(id);
        if (repository != null) {
            repository.setEnabled(!repository.getEnabled());
            return updateById(repository);
        }
        return false;
    }

    @Override
    public boolean existsByAiModelId(Long aiModelId) {
        return count(new LambdaQueryWrapper<Repository>()
                .eq(Repository::getAiModelId, aiModelId)) > 0;
    }
}
