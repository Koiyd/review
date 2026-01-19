package com.koi.review.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.koi.review.entity.po.RepositoryPrompt;
import org.apache.ibatis.annotations.Mapper;

/**
 * 仓库-Prompt 关联 Mapper
 */
@Mapper
public interface RepositoryPromptMapper extends BaseMapper<RepositoryPrompt> {
}
