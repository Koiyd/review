package com.koi.review.application.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.application.PromptApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.dto.PromptEdgeDTO;
import com.koi.review.entity.query.PromptTemplateQuery;
import com.koi.review.entity.dto.PromptTemplateSaveDTO;
import com.koi.review.entity.dto.PromptTemplateUpdateDTO;
import com.koi.review.entity.po.PromptTemplate;
import com.koi.review.entity.po.RepositoryPrompt;
import com.koi.review.enums.NodeType;
import com.koi.review.service.PromptTemplateService;
import com.koi.review.service.RepositoryPromptService;
import com.koi.review.entity.vo.PromptTemplateVO;
import com.koi.review.entity.vo.RepositoryPromptVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Prompt 模板应用服务实现
 */
@Service
@RequiredArgsConstructor
public class PromptApplicationImpl implements PromptApplication {

    private final PromptTemplateService promptTemplateService;
    private final RepositoryPromptService repositoryPromptService;

    @Override
    public PageDTO<PromptTemplateVO> page(PromptTemplateQuery query) {
        Page<PromptTemplate> entityPage = promptTemplateService.page(query);
        return toPageDTO(entityPage);
    }

    @Override
    public PromptTemplateVO getById(Long id) {
        PromptTemplate entity = promptTemplateService.getById(id);
        return toVo(entity);
    }

    @Override
    public Long save(PromptTemplateSaveDTO dto) {
        PromptTemplate entity = new PromptTemplate();
        BeanUtil.copyProperties(dto, entity);
        return promptTemplateService.saveTemplate(entity);
    }

    @Override
    public Boolean update(Long id, PromptTemplateUpdateDTO dto) {
        PromptTemplate entity = new PromptTemplate();
        BeanUtil.copyProperties(dto, entity);
        entity.setId(id);
        return promptTemplateService.updateTemplate(entity);
    }

    @Override
    public Boolean delete(Long id) {
        // 校验是否存在关联的边关系
        if (repositoryPromptService.existsByPromptId(id)) {
            throw new IllegalArgumentException("该Prompt模板已被仓库依赖图关联，无法删除");
        }
        return promptTemplateService.deleteTemplate(id);
    }

    @Override
    public List<PromptTemplateVO> getByType(String type) {
        List<PromptTemplate> entities = promptTemplateService.getByType(type);
        return entities.stream().map(this::toVo).toList();
    }

    // ==================== 依赖图操作 ====================

    @Override
    public void saveGraph(Long repositoryId, List<PromptEdgeDTO> edges) {
        List<RepositoryPrompt> entities = edges.stream().map(edge -> {
            RepositoryPrompt rp = new RepositoryPrompt();
            rp.setFromPromptId(edge.getFromPromptId());
            rp.setToPromptId(edge.getToPromptId());
            rp.setNodeType(edge.getNodeType());
            return rp;
        }).toList();
        repositoryPromptService.saveGraph(repositoryId, entities);
    }

    @Override
    public List<RepositoryPromptVO> getGraph(Long repositoryId) {
        List<RepositoryPrompt> edges = repositoryPromptService.getByRepositoryId(repositoryId);
        if (edges.isEmpty()) {
            return Collections.emptyList();
        }

        // 收集所有模板ID
        Set<Long> promptIds = new HashSet<>();
        edges.forEach(edge -> {
            promptIds.add(edge.getFromPromptId());
            if (edge.getToPromptId() != null) {
                promptIds.add(edge.getToPromptId());
            }
        });

        // 批量获取模板并转换为VO Map
        Map<Long, PromptTemplateVO> templateVoMap = promptTemplateService.listByIds(promptIds).stream()
                .collect(Collectors.toMap(PromptTemplate::getId, this::toVo));

        // 转换为 VO
        return edges.stream().map(edge -> {
            RepositoryPromptVO vo = new RepositoryPromptVO();
            BeanUtil.copyProperties(edge, vo);
            vo.setFromPrompt(templateVoMap.get(edge.getFromPromptId()));
            vo.setToPrompt(templateVoMap.get(edge.getToPromptId()));
            NodeType nodeType = NodeType.getByCode(edge.getNodeType());
            vo.setNodeTypeDesc(nodeType != null ? nodeType.getDesc() : null);
            return vo;
        }).toList();
    }

    @Override
    public List<PromptTemplateVO> getEntryPrompts(Long repositoryId) {
        List<RepositoryPrompt> entryEdges = repositoryPromptService.getEntryNodes(repositoryId);
        if (entryEdges.isEmpty()) {
            return Collections.emptyList();
        }
        // 获取入口模板ID（去重）
        Set<Long> entryPromptIds = entryEdges.stream()
                .map(RepositoryPrompt::getFromPromptId)
                .collect(Collectors.toSet());
        List<PromptTemplate> templates = promptTemplateService.listByIds(entryPromptIds);
        return templates.stream().map(this::toVo).toList();
    }

    @Override
    public List<PromptTemplateVO> getNextPrompts(Long repositoryId, Long promptId) {
        List<RepositoryPrompt> nextEdges = repositoryPromptService.getNextNodes(repositoryId, promptId);
        if (nextEdges.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> nextPromptIds = nextEdges.stream()
                .map(RepositoryPrompt::getToPromptId)
                .filter(Objects::nonNull)
                .toList();
        if (nextPromptIds.isEmpty()) {
            return Collections.emptyList();
        }
        List<PromptTemplate> templates = promptTemplateService.listByIds(nextPromptIds);
        return templates.stream().map(this::toVo).toList();
    }

    @Override
    public void deleteGraph(Long repositoryId) {
        repositoryPromptService.deleteByRepositoryId(repositoryId);
    }

    // ==================== 私有方法 ====================

    private PromptTemplateVO toVo(PromptTemplate entity) {
        if (entity == null) {
            return null;
        }
        PromptTemplateVO vo = new PromptTemplateVO();
        BeanUtil.copyProperties(entity, vo);
        return vo;
    }

    private PageDTO<PromptTemplateVO> toPageDTO(Page<PromptTemplate> entityPage) {
        return PageDTO.of(
                entityPage.getCurrent(),
                entityPage.getSize(),
                entityPage.getTotal(),
                entityPage.getRecords().stream().map(this::toVo).toList());
    }
}
