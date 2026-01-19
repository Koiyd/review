package com.koi.review.application;

import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.RepositoryQuery;
import com.koi.review.entity.dto.RepositorySaveDTO;
import com.koi.review.entity.dto.RepositoryUpdateDTO;
import com.koi.review.entity.vo.RepositoryVO;

/**
 * Git 仓库应用服务
 */
public interface RepositoryApplication {

    /**
     * 分页查询
     */
    PageDTO<RepositoryVO> page(RepositoryQuery query);

    /**
     * 获取详情
     */
    RepositoryVO getById(Long id);

    /**
     * 新增
     */
    Long save(RepositorySaveDTO dto);

    /**
     * 修改
     */
    Boolean update(Long id, RepositoryUpdateDTO dto);

    /**
     * 删除
     */
    Boolean delete(Long id);

    /**
     * 启用/禁用
     */
    Boolean toggle(Long id);
}
