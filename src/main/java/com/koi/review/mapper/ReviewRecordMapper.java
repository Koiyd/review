package com.koi.review.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.koi.review.entity.po.ReviewRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 审查记录 Mapper
 */
@Mapper
public interface ReviewRecordMapper extends BaseMapper<ReviewRecord> {
}
