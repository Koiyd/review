package com.koi.review.controller;

import com.koi.review.application.PromptApplication;
import com.koi.review.entity.dto.PromptEdgeDTO;
import com.koi.review.entity.vo.PromptTemplateVO;
import com.koi.review.entity.vo.RepositoryPromptVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 仓库 Prompt 依赖图 Controller
 */
@RestController
@RequestMapping("/api/repositories/{repositoryId}/prompt-graph")
@RequiredArgsConstructor
public class RepositoryPromptController {

    private final PromptApplication promptApplication;

    /**
     * 保存仓库的 Prompt 依赖图
     */
    @PostMapping
    public void saveGraph(@PathVariable Long repositoryId,
            @RequestBody @Valid List<PromptEdgeDTO> edges) {
        promptApplication.saveGraph(repositoryId, edges);
    }

    /**
     * 获取仓库的 Prompt 依赖图
     */
    @GetMapping
    public List<RepositoryPromptVO> getGraph(@PathVariable Long repositoryId) {
        return promptApplication.getGraph(repositoryId);
    }

    /**
     * 获取入口模板列表
     */
    @GetMapping("/entry")
    public List<PromptTemplateVO> getEntryPrompts(@PathVariable Long repositoryId) {
        return promptApplication.getEntryPrompts(repositoryId);
    }

    /**
     * 获取指定模板的后置模板列表
     */
    @GetMapping("/{promptId}/next")
    public List<PromptTemplateVO> getNextPrompts(@PathVariable Long repositoryId,
            @PathVariable Long promptId) {
        return promptApplication.getNextPrompts(repositoryId, promptId);
    }

    /**
     * 删除仓库的依赖图
     */
    @DeleteMapping
    public void deleteGraph(@PathVariable Long repositoryId) {
        promptApplication.deleteGraph(repositoryId);
    }
}
