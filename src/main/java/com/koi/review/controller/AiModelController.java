package com.koi.review.controller;

import com.koi.review.application.AiModelApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.AiModelQuery;
import com.koi.review.entity.dto.AiModelSaveDTO;
import com.koi.review.entity.dto.AiModelUpdateDTO;
import com.koi.review.entity.vo.AiModelVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * AI 模型配置 Controller
 */
@RestController
@RequestMapping("/api/ai-models")
@RequiredArgsConstructor
public class AiModelController {

    private final AiModelApplication aiModelApplication;

    /**
     * 分页查询
     */
    @GetMapping
    public PageDTO<AiModelVO> page(AiModelQuery query) {
        return aiModelApplication.page(query);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public AiModelVO getById(@PathVariable Long id) {
        return aiModelApplication.getById(id);
    }

    /**
     * 新增
     */
    @PostMapping
    public Long save(@RequestBody @Valid AiModelSaveDTO dto) {
        return aiModelApplication.save(dto);
    }

    /**
     * 修改
     */
    @PutMapping("/{id}")
    public Boolean update(@PathVariable Long id, @RequestBody @Valid AiModelUpdateDTO dto) {
        return aiModelApplication.update(id, dto);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return aiModelApplication.delete(id);
    }

    /**
     * 获取默认配置
     */
    @GetMapping("/default")
    public AiModelVO getDefault() {
        return aiModelApplication.getDefault();
    }
}
