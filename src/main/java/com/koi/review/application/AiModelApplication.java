package com.koi.review.application;

import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.AiModelQuery;
import com.koi.review.entity.dto.AiModelSaveDTO;
import com.koi.review.entity.dto.AiModelUpdateDTO;
import com.koi.review.entity.vo.AiModelVO;

/**
 * AI 模型应用服务
 */
public interface AiModelApplication {

    /**
     * 分页查询
     */
    PageDTO<AiModelVO> page(AiModelQuery query);

    /**
     * 获取详情
     */
    AiModelVO getById(Long id);

    /**
     * 新增
     */
    Long save(AiModelSaveDTO dto);

    /**
     * 修改
     */
    Boolean update(Long id, AiModelUpdateDTO dto);

    /**
     * 删除
     */
    Boolean delete(Long id);

    /**
     * 获取默认配置
     */
    AiModelVO getDefault();
}
