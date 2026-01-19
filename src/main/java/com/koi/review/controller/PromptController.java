package com.koi.review.controller;

import com.koi.review.application.PromptApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.PromptTemplateQuery;
import com.koi.review.entity.dto.PromptTemplateSaveDTO;
import com.koi.review.entity.dto.PromptTemplateUpdateDTO;
import com.koi.review.entity.vo.PromptTemplateVO;
import jakarta.validation.Valid;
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

    private final PromptApplication promptApplication;

    /**
     * 分页查询
     */
    @GetMapping
    public PageDTO<PromptTemplateVO> page(PromptTemplateQuery query) {
        return promptApplication.page(query);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public PromptTemplateVO getById(@PathVariable Long id) {
        return promptApplication.getById(id);
    }

    /**
     * 新增
     */
    @PostMapping
    public Long save(@RequestBody @Valid PromptTemplateSaveDTO dto) {
        return promptApplication.save(dto);
    }

    /**
     * 修改
     */
    @PutMapping("/{id}")
    public Boolean update(@PathVariable Long id, @RequestBody @Valid PromptTemplateUpdateDTO dto) {
        return promptApplication.update(id, dto);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return promptApplication.delete(id);
    }

    /**
     * 根据类型获取列表
     */
    @GetMapping("/type/{type}")
    public List<PromptTemplateVO> getByType(@PathVariable String type) {
        return promptApplication.getByType(type);
    }
}
