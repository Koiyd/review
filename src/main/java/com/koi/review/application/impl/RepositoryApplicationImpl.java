package com.koi.review.application.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.application.RepositoryApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.RepositoryQuery;
import com.koi.review.entity.dto.RepositorySaveDTO;
import com.koi.review.entity.dto.RepositoryUpdateDTO;
import com.koi.review.entity.po.AiModel;
import com.koi.review.entity.po.Repository;
import com.koi.review.service.AiModelService;
import com.koi.review.service.RepositoryService;
import com.koi.review.entity.vo.AiModelVO;
import com.koi.review.entity.vo.RepositoryVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Git 仓库应用服务实现
 */
@Service
@RequiredArgsConstructor
public class RepositoryApplicationImpl implements RepositoryApplication {

    private final RepositoryService repositoryService;
    private final AiModelService aiModelService;

    @Override
    public PageDTO<RepositoryVO> page(RepositoryQuery query) {
        Page<Repository> entityPage = repositoryService.page(query);
        return toPageDTO(entityPage);
    }

    @Override
    public RepositoryVO getById(Long id) {
        Repository entity = repositoryService.getById(id);
        return toVo(entity);
    }

    @Override
    public Long save(RepositorySaveDTO dto) {
        Repository entity = new Repository();
        BeanUtil.copyProperties(dto, entity);
        return repositoryService.saveRepository(entity);
    }

    @Override
    public Boolean update(Long id, RepositoryUpdateDTO dto) {
        Repository entity = new Repository();
        BeanUtil.copyProperties(dto, entity);
        entity.setId(id);
        return repositoryService.updateById(entity);
    }

    @Override
    public Boolean delete(Long id) {
        return repositoryService.removeById(id);
    }

    @Override
    public Boolean toggle(Long id) {
        return repositoryService.toggle(id);
    }

    /**
     * 单条查询转换（会查询关联数据）
     */
    private RepositoryVO toVo(Repository entity) {
        if (entity == null) {
            return null;
        }
        RepositoryVO vo = new RepositoryVO();
        BeanUtil.copyProperties(entity, vo);
        // 填充关联的 AI 模型
        if (entity.getAiModelId() != null) {
            AiModel aiModel = aiModelService.getById(entity.getAiModelId());
            vo.setAiModel(toAiModelVo(aiModel));
        }
        return vo;
    }

    /**
     * 分页查询转换（批量获取关联数据，避免N+1）
     */
    private PageDTO<RepositoryVO> toPageDTO(Page<Repository> entityPage) {
        List<Repository> records = entityPage.getRecords();
        if (records.isEmpty()) {
            return PageDTO.empty(entityPage);
        }

        // 批量获取关联的 AI 模型
        Set<Long> aiModelIds = records.stream()
                .map(Repository::getAiModelId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Map<Long, AiModel> aiModelMap = aiModelIds.isEmpty() ? Map.of()
                : aiModelService.listByIds(aiModelIds).stream()
                        .collect(Collectors.toMap(AiModel::getId, Function.identity()));

        // 转换为 VO
        List<RepositoryVO> voList = records.stream().map(entity -> {
            RepositoryVO vo = new RepositoryVO();
            BeanUtil.copyProperties(entity, vo);
            if (entity.getAiModelId() != null) {
                AiModel aiModel = aiModelMap.get(entity.getAiModelId());
                vo.setAiModel(toAiModelVo(aiModel));
            }
            return vo;
        }).toList();

        return PageDTO.of(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal(), voList);
    }

    private AiModelVO toAiModelVo(AiModel aiModel) {
        AiModelVO vo = new AiModelVO();
        BeanUtil.copyProperties(aiModel, vo);
        return vo;
    }
}
