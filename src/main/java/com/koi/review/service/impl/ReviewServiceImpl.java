package com.koi.review.service.impl;

import com.alibaba.cloud.ai.graph.agent.ReactAgent;
import com.koi.review.entity.AiModel;
import com.koi.review.entity.PromptTemplate;
import com.koi.review.entity.Repository;
import com.koi.review.entity.ReviewRecord;
import com.koi.review.enums.ReviewStatus;
import com.koi.review.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 代码审查核心 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRecordService reviewRecordService;
    private final RepositoryService repositoryService;
    private final PromptTemplateService promptTemplateService;
    private final AiModelService aiModelService;
    private final GitPlatformService gitPlatformService;

    @Async
    @Override
    public void executeReview(Long reviewRecordId) {
        ReviewRecord record = reviewRecordService.getById(reviewRecordId);
        if (record == null) {
            log.error("Review record not found: {}", reviewRecordId);
            return;
        }

        try {
            // 更新状态为审查中
            reviewRecordService.updateStatus(record.getId(), ReviewStatus.REVIEWING.getCode(), null, null);

            // 获取仓库信息
            Repository repository = repositoryService.getById(record.getRepositoryId());
            if (repository == null) {
                throw new RuntimeException("Repository not found: " + record.getRepositoryId());
            }

            // 获取 AI 模型配置
            AiModel aiModel = repository.getAiModelId() != null
                    ? aiModelService.getById(repository.getAiModelId())
                    : aiModelService.getDefaultModel();
            if (aiModel == null) {
                throw new RuntimeException("No AI model configured");
            }

            // 获取代码差异
            String diffContent = gitPlatformService.getDiff(repository, record.getMrIid());
            if (diffContent == null || diffContent.isEmpty()) {
                throw new RuntimeException("Failed to get diff content");
            }

            // 获取仓库绑定的 Prompt 列表
            List<PromptTemplate> prompts = promptTemplateService.getByRepositoryId(repository.getId());
            if (prompts.isEmpty()) {
                // 使用默认的通用审查 Prompt
                prompts = promptTemplateService.getByType("general");
            }

            // 构建完整的 Prompt
            String systemPrompt = prompts.stream()
                    .map(PromptTemplate::getContent)
                    .collect(Collectors.joining("\n\n---\n\n"));

            String userPrompt = "请审查以下代码变更：\n\n```diff\n" + diffContent + "\n```";

            // 调用 AI 进行审查
            ChatModel chatModel = OllamaChatModel.builder().build();
            ReactAgent.builder().model()

            // 更新审查结果
            reviewRecordService.updateStatus(record.getId(), ReviewStatus.COMPLETED.getCode(), reviewResult, null);

            // 发送评论到 Git 平台
            gitPlatformService.postComment(repository, record.getMrIid(), reviewResult);
            reviewRecordService.markCommentPosted(record.getId());
            log.info("Review completed for record: {}", reviewRecordId);

        } catch (Exception e) {
            log.error("Review failed for record: {}", reviewRecordId, e);
            reviewRecordService.updateStatus(record.getId(), ReviewStatus.FAILED.getCode(), null, e.getMessage());
        }
    }
}
