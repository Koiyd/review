package com.koi.review.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.entity.PromptTemplate;
import com.koi.review.service.PromptTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Prompt 模板 Controller
 */
@RestController
@RequestMapping("/api/prompts")
@RequiredArgsConstructor
public class PromptController {

    private final PromptTemplateService promptTemplateService;

    /**
     * 分页查询
     */
    @GetMapping
    public Page<PromptTemplate> page(@RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type) {
        return promptTemplateService.page(current, size, name, type);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public PromptTemplate getById(@PathVariable Long id) {
        return promptTemplateService.getById(id);
    }

    /**
     * 新增
     */
    @PostMapping
    public Long save(@RequestBody PromptTemplate promptTemplate) {
        return promptTemplateService.saveTemplate(promptTemplate);
    }

    /**
     * 修改
     */
    @PutMapping("/{id}")
    public Boolean update(@PathVariable Long id, @RequestBody PromptTemplate promptTemplate) {
        promptTemplate.setId(id);
        return promptTemplateService.updateTemplate(promptTemplate);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return promptTemplateService.deleteTemplate(id);
    }

    /**
     * 根据类型获取列表
     */
    @GetMapping("/type/{type}")
    public List<PromptTemplate> getByType(@PathVariable String type) {
        return promptTemplateService.getByType(type);
    }

    /**
     * 获取仓库绑定的 Prompt 列表
     */
    @GetMapping("/repository/{repositoryId}")
    public List<PromptTemplate> getByRepositoryId(@PathVariable Long repositoryId) {
        return promptTemplateService.getByRepositoryId(repositoryId);
    }
}
