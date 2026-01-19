package com.koi.review.application.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.application.ReviewApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.ReviewRecordQuery;
import com.koi.review.entity.po.AiModel;
import com.koi.review.entity.po.Repository;
import com.koi.review.entity.po.ReviewRecord;
import com.koi.review.enums.ReviewStatus;
import com.koi.review.service.AiModelService;
import com.koi.review.service.RepositoryService;
import com.koi.review.service.ReviewRecordService;
import com.koi.review.entity.vo.AiModelVO;
import com.koi.review.entity.vo.RepositoryVO;
import com.koi.review.entity.vo.ReviewRecordVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 审查记录应用服务实现
 */
@Service
@RequiredArgsConstructor
public class ReviewApplicationImpl implements ReviewApplication {

    private final ReviewRecordService reviewRecordService;
    private final RepositoryService repositoryService;
    private final AiModelService aiModelService;

    @Override
    public PageDTO<ReviewRecordVO> page(ReviewRecordQuery query) {
        Page<ReviewRecord> entityPage = reviewRecordService.page(query);
        return toPageDTO(entityPage);
    }

    @Override
    public ReviewRecordVO getById(Long id) {
        ReviewRecord entity = reviewRecordService.getById(id);
        return toVo(entity);
    }

    @Override
    public Boolean delete(Long id) {
        return reviewRecordService.removeById(id);
    }

    /**
     * 单条查询转换（会查询关联数据）
     */
    private ReviewRecordVO toVo(ReviewRecord entity) {
        if (entity == null) {
            return null;
        }
        ReviewRecordVO vo = new ReviewRecordVO();
        BeanUtil.copyProperties(entity, vo);
        // 填充状态描述
        if (entity.getStatus() != null) {
            vo.setStatusDesc(ReviewStatus.getDescByCode(entity.getStatus()));
        }
        // 填充关联的仓库
        if (entity.getRepositoryId() != null) {
            Repository repository = repositoryService.getById(entity.getRepositoryId());
            if (repository != null) {
                vo.setRepository(toRepositoryVo(repository));
            }
        }
        // 填充关联的 AI 模型
        if (entity.getAiModelId() != null) {
            AiModel aiModel = aiModelService.getById(entity.getAiModelId());
            if (aiModel != null) {
                vo.setAiModel(toAiModelVo(aiModel));
            }
        }
        return vo;
    }

    /**
     * 分页查询转换（批量获取关联数据，避免N+1）
     */
    private PageDTO<ReviewRecordVO> toPageDTO(Page<ReviewRecord> entityPage) {
        List<ReviewRecord> records = entityPage.getRecords();
        if (records.isEmpty()) {
            return PageDTO.of(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal(), List.of());
        }

        // 批量获取关联的仓库
        Set<Long> repositoryIds = records.stream()
                .map(ReviewRecord::getRepositoryId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Map<Long, Repository> repositoryMap = repositoryIds.isEmpty() ? Map.of()
                : repositoryService.listByIds(repositoryIds).stream()
                        .collect(Collectors.toMap(Repository::getId, Function.identity()));

        // 批量获取关联的 AI 模型
        Set<Long> aiModelIds = records.stream()
                .map(ReviewRecord::getAiModelId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Map<Long, AiModel> aiModelMap = aiModelIds.isEmpty() ? Map.of()
                : aiModelService.listByIds(aiModelIds).stream()
                        .collect(Collectors.toMap(AiModel::getId, Function.identity()));

        // 转换为 VO
        List<ReviewRecordVO> voList = records.stream().map(entity -> {
            ReviewRecordVO vo = new ReviewRecordVO();
            BeanUtil.copyProperties(entity, vo);
            // 填充状态描述
            if (entity.getStatus() != null) {
                vo.setStatusDesc(ReviewStatus.getDescByCode(entity.getStatus()));
            }
            // 填充关联的仓库
            if (entity.getRepositoryId() != null) {
                Repository repository = repositoryMap.get(entity.getRepositoryId());
                if (repository != null) {
                    vo.setRepository(toRepositoryVo(repository));
                }
            }
            // 填充关联的 AI 模型
            if (entity.getAiModelId() != null) {
                AiModel aiModel = aiModelMap.get(entity.getAiModelId());
                if (aiModel != null) {
                    vo.setAiModel(toAiModelVo(aiModel));
                }
            }
            return vo;
        }).toList();

        return PageDTO.of(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal(), voList);
    }

    private RepositoryVO toRepositoryVo(Repository repository) {
        RepositoryVO vo = new RepositoryVO();
        BeanUtil.copyProperties(repository, vo);
        return vo;
    }

    private AiModelVO toAiModelVo(AiModel aiModel) {
        AiModelVO vo = new AiModelVO();
        BeanUtil.copyProperties(aiModel, vo);
        return vo;
    }
}
