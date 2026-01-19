package com.koi.review.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.koi.review.entity.po.AiModel;
import org.apache.ibatis.annotations.Mapper;

/**
 * AI 模型配置 Mapper
 */
@Mapper
public interface AiModelMapper extends BaseMapper<AiModel> {
}
