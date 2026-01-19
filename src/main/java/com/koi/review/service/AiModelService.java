package com.koi.review.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.koi.review.entity.query.AiModelQuery;
import com.koi.review.entity.po.AiModel;

/**
 * AI 模型配置 Service
 */
public interface AiModelService extends IService<AiModel> {

    /**
     * 分页查询
     */
    Page<AiModel> page(AiModelQuery query);

    /**
     * 获取默认 AI 模型配置
     */
    AiModel getDefaultModel();

    /**
     * 新增（返回 ID）
     */
    Long saveModel(AiModel aiModel);

    /**
     * 修改
     */
    boolean updateModel(AiModel aiModel);

    /**
     * 检查名称是否已存在
     */
    boolean existsByName(String name);
}
