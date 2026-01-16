package com.koi.review.controller;

import com.koi.review.entity.RepositoryPrompt;
import com.koi.review.service.RepositoryPromptService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 仓库-Prompt 绑定 Controller
 */
@RestController
@RequestMapping("/api/repository-prompts")
@RequiredArgsConstructor
public class RepositoryPromptController {

    private final RepositoryPromptService repositoryPromptService;

    /**
     * 绑定 Prompt 到仓库
     */
    @PostMapping("/{repositoryId}/bind")
    public void bind(@PathVariable Long repositoryId,
            @RequestBody List<Long> promptTemplateIds) {
        repositoryPromptService.bindPrompts(repositoryId, promptTemplateIds);
    }

    /**
     * 解绑 Prompt
     */
    @DeleteMapping("/{repositoryId}/unbind/{promptTemplateId}")
    public void unbind(@PathVariable Long repositoryId,
            @PathVariable Long promptTemplateId) {
        repositoryPromptService.unbindPrompt(repositoryId, promptTemplateId);
    }

    /**
     * 获取仓库的 Prompt 绑定列表
     */
    @GetMapping("/{repositoryId}")
    public List<RepositoryPrompt> getByRepositoryId(@PathVariable Long repositoryId) {
        return repositoryPromptService.getByRepositoryId(repositoryId);
    }
}
