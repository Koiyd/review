package com.koi.review.service.impl;

import cn.hutool.core.map.MapUtil;
import com.koi.review.entity.Repository;
import com.koi.review.entity.ReviewRecord;
import com.koi.review.enums.GitPlatform;
import com.koi.review.service.RepositoryService;
import com.koi.review.service.ReviewRecordService;
import com.koi.review.service.ReviewService;
import com.koi.review.service.WebhookService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Webhook 处理 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WebhookServiceImpl implements WebhookService {

    private final RepositoryService repositoryService;
    private final ReviewRecordService reviewRecordService;
    private final ReviewService reviewService;

    @Override
    public void handleWebhook(Long repositoryId, HttpServletRequest request, Map<String, Object> payload) {
        // 获取仓库
        Repository repository = repositoryService.getById(repositoryId);
        if (repository == null || !repository.getEnabled()) {
            log.warn("Repository not found or disabled: {}", repositoryId);
            return;
        }

        // 根据仓库配置的平台类型处理
        GitPlatform platform = GitPlatform.fromCode(repository.getPlatform());
        if (platform == null) {
            log.error("Unknown platform for repository: {}", repositoryId);
            return;
        }

        switch (platform) {
            case GITLAB -> handleGitLab(repository, request, payload);
            case GITHUB -> handleGitHub(repository, request, payload);
            case GITEE -> handleGitee(repository, request, payload);
        }
    }

    private void handleGitLab(Repository repository, HttpServletRequest request, Map<String, Object> payload) {
        // 验证 token
        String token = request.getHeader("X-Gitlab-Token");
        if (repository.getWebhookSecret() != null && !repository.getWebhookSecret().equals(token)) {
            log.warn("Invalid webhook token for repository: {}", repository.getId());
            return;
        }

        // 获取事件类型
        String event = request.getHeader("X-Gitlab-Event");
        if (!"Merge Request Hook".equals(event)) {
            log.debug("Ignoring non-MR event: {}", event);
            return;
        }

        // 解析 MR 事件
        Map<String, Object> objectAttributes = MapUtil.get(payload, "object_attributes", Map.class);
        if (objectAttributes == null) {
            return;
        }

        String action = MapUtil.getStr(objectAttributes, "action");
        if (!"open".equals(action) && !"update".equals(action)) {
            log.debug("Ignoring MR action: {}", action);
            return;
        }

        // 创建审查记录
        String mrId = MapUtil.getStr(objectAttributes, "id");
        String mrIid = MapUtil.getStr(objectAttributes, "iid");
        String mrTitle = MapUtil.getStr(objectAttributes, "title");
        String mrUrl = MapUtil.getStr(objectAttributes, "url");
        String sourceBranch = MapUtil.getStr(objectAttributes, "source_branch");
        String targetBranch = MapUtil.getStr(objectAttributes, "target_branch");

        Map<String, Object> user = MapUtil.get(payload, "user", Map.class);
        String authorName = user != null ? MapUtil.getStr(user, "name") : null;
        String authorEmail = user != null ? MapUtil.getStr(user, "email") : null;

        ReviewRecord record = reviewRecordService.createReviewRecord(
                repository.getId(), mrId, mrIid, mrTitle, mrUrl,
                sourceBranch, targetBranch, authorName, authorEmail);

        reviewService.executeReview(record.getId());
    }

    private void handleGitHub(Repository repository, HttpServletRequest request, Map<String, Object> payload) {
        // TODO: 验证 signature
        String event = request.getHeader("X-GitHub-Event");
        if (!"pull_request".equals(event)) {
            log.debug("Ignoring non-PR event: {}", event);
            return;
        }

        String action = MapUtil.getStr(payload, "action");
        if (!"opened".equals(action) && !"synchronize".equals(action)) {
            log.debug("Ignoring PR action: {}", action);
            return;
        }

        Map<String, Object> pullRequest = MapUtil.get(payload, "pull_request", Map.class);
        if (pullRequest == null) {
            return;
        }

        String mrId = MapUtil.getStr(pullRequest, "id");
        String mrIid = MapUtil.getStr(pullRequest, "number");
        String mrTitle = MapUtil.getStr(pullRequest, "title");
        String mrUrl = MapUtil.getStr(pullRequest, "html_url");

        Map<String, Object> head = MapUtil.get(pullRequest, "head", Map.class);
        Map<String, Object> base = MapUtil.get(pullRequest, "base", Map.class);
        String sourceBranch = head != null ? MapUtil.getStr(head, "ref") : null;
        String targetBranch = base != null ? MapUtil.getStr(base, "ref") : null;

        Map<String, Object> user = MapUtil.get(pullRequest, "user", Map.class);
        String authorName = user != null ? MapUtil.getStr(user, "login") : null;

        ReviewRecord record = reviewRecordService.createReviewRecord(
                repository.getId(), mrId, mrIid, mrTitle, mrUrl,
                sourceBranch, targetBranch, authorName, null);

        reviewService.executeReview(record.getId());
    }

    private void handleGitee(Repository repository, HttpServletRequest request, Map<String, Object> payload) {
        String token = request.getHeader("X-Gitee-Token");
        if (repository.getWebhookSecret() != null && !repository.getWebhookSecret().equals(token)) {
            log.warn("Invalid webhook token for repository: {}", repository.getId());
            return;
        }

        String action = MapUtil.getStr(payload, "action");
        if (!"open".equals(action) && !"update".equals(action)) {
            log.debug("Ignoring MR action: {}", action);
            return;
        }

        Map<String, Object> pullRequest = MapUtil.get(payload, "pull_request", Map.class);
        if (pullRequest == null) {
            return;
        }

        String mrId = MapUtil.getStr(pullRequest, "id");
        String mrIid = MapUtil.getStr(pullRequest, "number");
        String mrTitle = MapUtil.getStr(pullRequest, "title");
        String mrUrl = MapUtil.getStr(pullRequest, "html_url");

        Map<String, Object> head = MapUtil.get(pullRequest, "head", Map.class);
        Map<String, Object> base = MapUtil.get(pullRequest, "base", Map.class);
        String sourceBranch = head != null ? MapUtil.getStr(head, "ref") : null;
        String targetBranch = base != null ? MapUtil.getStr(base, "ref") : null;

        Map<String, Object> user = MapUtil.get(pullRequest, "user", Map.class);
        String authorName = user != null ? MapUtil.getStr(user, "login") : null;
        String authorEmail = user != null ? MapUtil.getStr(user, "email") : null;

        ReviewRecord record = reviewRecordService.createReviewRecord(
                repository.getId(), mrId, mrIid, mrTitle, mrUrl,
                sourceBranch, targetBranch, authorName, authorEmail);

        reviewService.executeReview(record.getId());
    }
}
