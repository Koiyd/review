package com.koi.review.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.koi.review.entity.po.Repository;
import org.apache.ibatis.annotations.Mapper;

/**
 * Git 仓库 Mapper
 */
@Mapper
public interface RepositoryMapper extends BaseMapper<Repository> {
}
