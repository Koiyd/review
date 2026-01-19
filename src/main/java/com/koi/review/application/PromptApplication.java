package com.koi.review.application;

import com.koi.review.common.PageDTO;
import com.koi.review.entity.dto.PromptEdgeDTO;
import com.koi.review.entity.query.PromptTemplateQuery;
import com.koi.review.entity.dto.PromptTemplateSaveDTO;
import com.koi.review.entity.dto.PromptTemplateUpdateDTO;
import com.koi.review.entity.vo.PromptTemplateVO;
import com.koi.review.entity.vo.RepositoryPromptVO;

import java.util.List;

/**
 * Prompt 模板应用服务
 */
public interface PromptApplication {

    /**
     * 分页查询
     */
    PageDTO<PromptTemplateVO> page(PromptTemplateQuery query);

    /**
     * 获取详情
     */
    PromptTemplateVO getById(Long id);

    /**
     * 新增
     */
    Long save(PromptTemplateSaveDTO dto);

    /**
     * 修改
     */
    Boolean update(Long id, PromptTemplateUpdateDTO dto);

    /**
     * 删除
     */
    Boolean delete(Long id);

    /**
     * 根据类型获取列表
     */
    List<PromptTemplateVO> getByType(String type);

    // ==================== 依赖图操作 ====================

    /**
     * 保存仓库的 Prompt 依赖图
     *
     * @param repositoryId 仓库ID
     * @param edges        边关系列表
     */
    void saveGraph(Long repositoryId, List<PromptEdgeDTO> edges);

    /**
     * 获取仓库的 Prompt 依赖图
     */
    List<RepositoryPromptVO> getGraph(Long repositoryId);

    /**
     * 获取仓库的入口模板列表
     */
    List<PromptTemplateVO> getEntryPrompts(Long repositoryId);

    /**
     * 获取指定模板的后置模板列表
     */
    List<PromptTemplateVO> getNextPrompts(Long repositoryId, Long promptId);

    /**
     * 删除仓库的依赖图
     */
    void deleteGraph(Long repositoryId);
}
