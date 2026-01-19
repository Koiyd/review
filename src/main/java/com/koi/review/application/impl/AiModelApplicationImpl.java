package com.koi.review.application.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.application.AiModelApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.AiModelQuery;
import com.koi.review.entity.dto.AiModelSaveDTO;
import com.koi.review.entity.dto.AiModelUpdateDTO;
import com.koi.review.entity.po.AiModel;
import com.koi.review.service.AiModelService;
import com.koi.review.service.RepositoryService;
import com.koi.review.entity.vo.AiModelVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * AI 模型应用服务实现
 */
@Service
@RequiredArgsConstructor
public class AiModelApplicationImpl implements AiModelApplication {

    private final AiModelService aiModelService;
    private final RepositoryService repositoryService;

    @Override
    public PageDTO<AiModelVO> page(AiModelQuery query) {
        Page<AiModel> entityPage = aiModelService.page(query);
        return toPageDTO(entityPage);
    }

    @Override
    public AiModelVO getById(Long id) {
        AiModel entity = aiModelService.getById(id);
        return toVo(entity);
    }

    @Override
    public Long save(AiModelSaveDTO dto) {
        // 判断名称是否已经存在
        if (aiModelService.existsByName(dto.getName())) {
            throw new IllegalArgumentException("AI模型名称已存在: " + dto.getName());
        }
        AiModel entity = new AiModel();
        BeanUtil.copyProperties(dto, entity);
        return aiModelService.saveModel(entity);
    }

    @Override
    public Boolean update(Long id, AiModelUpdateDTO dto) {
        if (aiModelService.existsByName(dto.getName())) {
            throw new IllegalArgumentException("AI模型名称已存在: " + dto.getName());
        }
        AiModel entity = new AiModel();
        BeanUtil.copyProperties(dto, entity);
        entity.setId(id);

        return aiModelService.updateModel(entity);
    }

    @Override
    public Boolean delete(Long id) {
        // 校验是否存在关联的仓库
        if (repositoryService.existsByAiModelId(id)) {
            throw new IllegalArgumentException("该AI模型已被仓库关联，无法删除");
        }
        return aiModelService.removeById(id);
    }

    @Override
    public AiModelVO getDefault() {
        AiModel entity = aiModelService.getDefaultModel();
        return toVo(entity);
    }

    private AiModelVO toVo(AiModel entity) {
        if (entity == null) {
            return null;
        }
        AiModelVO vo = new AiModelVO();
        BeanUtil.copyProperties(entity, vo);
        return vo;
    }

    private PageDTO<AiModelVO> toPageDTO(Page<AiModel> entityPage) {
        return PageDTO.of(
                entityPage.getCurrent(),
                entityPage.getSize(),
                entityPage.getTotal(),
                entityPage.getRecords().stream().map(this::toVo).toList());
    }
}
