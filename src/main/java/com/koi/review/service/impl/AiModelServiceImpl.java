package com.koi.review.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.koi.review.entity.query.AiModelQuery;
import com.koi.review.entity.po.AiModel;
import com.koi.review.mapper.AiModelMapper;
import com.koi.review.service.AiModelService;
import org.springframework.stereotype.Service;

/**
 * AI 模型配置 Service 实现
 */
@Service
public class AiModelServiceImpl extends ServiceImpl<AiModelMapper, AiModel> implements AiModelService {

    @Override
    public Page<AiModel> page(AiModelQuery query) {
        return page(new Page<>(query.getCurrent(), query.getSize()),
                new LambdaQueryWrapper<AiModel>()
                        .like(query.getName() != null, AiModel::getName, query.getName())
                        .eq(query.getProvider() != null, AiModel::getProvider, query.getProvider())
                        .orderByDesc(AiModel::getIsDefault)
                        .orderByDesc(AiModel::getCreateTime));
    }

    @Override
    public AiModel getDefaultModel() {
        return getOne(new LambdaQueryWrapper<AiModel>()
                .eq(AiModel::getIsDefault, true)
                .last("LIMIT 1"));
    }

    @Override
    public Long saveModel(AiModel aiModel) {
        // 如果设为默认，先取消其他默认配置
        if (Boolean.TRUE.equals(aiModel.getIsDefault())) {
            lambdaUpdate()
                    .eq(AiModel::getIsDefault, true)
                    .set(AiModel::getIsDefault, false)
                    .update();
        }
        save(aiModel);
        return aiModel.getId();
    }

    @Override
    public boolean updateModel(AiModel aiModel) {
        // 如果设为默认，先取消其他默认配置
        if (Boolean.TRUE.equals(aiModel.getIsDefault())) {
            lambdaUpdate()
                    .ne(AiModel::getId, aiModel.getId())
                    .eq(AiModel::getIsDefault, true)
                    .set(AiModel::getIsDefault, false)
                    .update();
        }
        return updateById(aiModel);
    }

    @Override
    public boolean existsByName(String name) {
        return count(new LambdaQueryWrapper<AiModel>()
                .eq(AiModel::getName, name)) > 0;
    }
}
