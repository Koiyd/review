package com.koi.review.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.entity.AiModel;
import com.koi.review.service.AiModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * AI 模型配置 Controller
 */
@RestController
@RequestMapping("/api/ai-models")
@RequiredArgsConstructor
public class AiModelController {

    private final AiModelService aiModelService;

    /**
     * 分页查询
     */
    @GetMapping
    public Page<AiModel> page(@RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String provider) {
        return aiModelService.page(current, size, name, provider);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public AiModel getById(@PathVariable Long id) {
        return aiModelService.getById(id);
    }

    /**
     * 新增
     */
    @PostMapping
    public Long save(@RequestBody AiModel aiModel) {
        return aiModelService.saveModel(aiModel);
    }

    /**
     * 修改
     */
    @PutMapping("/{id}")
    public Boolean update(@PathVariable Long id, @RequestBody AiModel aiModel) {
        aiModel.setId(id);
        return aiModelService.updateModel(aiModel);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return aiModelService.removeById(id);
    }

    /**
     * 获取默认配置
     */
    @GetMapping("/default")
    public AiModel getDefault() {
        return aiModelService.getDefaultModel();
    }
}
