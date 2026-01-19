package com.koi.review.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.koi.review.entity.po.PromptTemplate;
import org.apache.ibatis.annotations.Mapper;

/**
 * Prompt 模板 Mapper
 */
@Mapper
public interface PromptTemplateMapper extends BaseMapper<PromptTemplate> {
}
