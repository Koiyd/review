package com.koi.review.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.koi.review.entity.po.Repository;
import com.koi.review.enums.GitPlatform;
import com.koi.review.service.GitPlatformService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Git 平台 Service 实现
 */
@Slf4j
@Service
public class GitPlatformServiceImpl implements GitPlatformService {

    @Override
    public String getDiff(Repository repository, String mrIid) {
        GitPlatform platform = GitPlatform.fromCode(repository.getPlatform());
        if (platform == null) {
            log.error("Unknown platform: {}", repository.getPlatform());
            return null;
        }

        return switch (platform) {
            case GITLAB -> getGitLabDiff(repository, mrIid);
            case GITHUB -> getGitHubDiff(repository, mrIid);
            case GITEE -> getGiteeDiff(repository, mrIid);
        };
    }

    @Override
    public void postComment(Repository repository, String mrIid, String comment) {
        GitPlatform platform = GitPlatform.fromCode(repository.getPlatform());
        if (platform == null) {
            log.error("Unknown platform: {}", repository.getPlatform());
            return;
        }

        switch (platform) {
            case GITLAB -> postGitLabComment(repository, mrIid, comment);
            case GITHUB -> postGitHubComment(repository, mrIid, comment);
            case GITEE -> postGiteeComment(repository, mrIid, comment);
        }
    }

    // ==================== GitLab ====================

    private String getGitLabDiff(Repository repository, String mrIid) {
        String baseUrl = getGitLabBaseUrl(repository);
        String url = String.format("%s/api/v4/projects/%s/merge_requests/%s/changes",
                baseUrl, encodeProjectPath(repository.getFullName()), mrIid);

        try {
            HttpResponse response = HttpRequest.get(url)
                    .header("PRIVATE-TOKEN", repository.getAccessToken())
                    .execute();

            if (response.isOk()) {
                JSONObject json = JSON.parseObject(response.body());
                // 从 changes 数组构建 diff 字符串
                StringBuilder diff = new StringBuilder();
                json.getJSONArray("changes").forEach(change -> {
                    JSONObject c = (JSONObject) change;
                    diff.append("--- ").append(c.getString("old_path")).append("\n");
                    diff.append("+++ ").append(c.getString("new_path")).append("\n");
                    diff.append(c.getString("diff")).append("\n");
                });
                return diff.toString();
            }
            log.error("Failed to get GitLab diff: {}", response.body());
        } catch (Exception e) {
            log.error("Error getting GitLab diff", e);
        }
        return null;
    }

    private void postGitLabComment(Repository repository, String mrIid, String comment) {
        String baseUrl = getGitLabBaseUrl(repository);
        String url = String.format("%s/api/v4/projects/%s/merge_requests/%s/notes",
                baseUrl, encodeProjectPath(repository.getFullName()), mrIid);

        try {
            Map<String, Object> body = new HashMap<>();
            body.put("body", comment);

            HttpResponse response = HttpRequest.post(url)
                    .header("PRIVATE-TOKEN", repository.getAccessToken())
                    .header("Content-Type", "application/json")
                    .body(JSON.toJSONString(body))
                    .execute();

            if (!response.isOk()) {
                log.error("Failed to post GitLab comment: {}", response.body());
            }
        } catch (Exception e) {
            log.error("Error posting GitLab comment", e);
        }
    }

    private String getGitLabBaseUrl(Repository repository) {
        return StrUtil.isNotBlank(repository.getApiBaseUrl())
                ? repository.getApiBaseUrl()
                : "https://gitlab.com";
    }

    // ==================== GitHub ====================

    private String getGitHubDiff(Repository repository, String prNumber) {
        String baseUrl = getGitHubBaseUrl(repository);
        String url = String.format("%s/repos/%s/pulls/%s",
                baseUrl, repository.getFullName(), prNumber);

        try {
            HttpResponse response = HttpRequest.get(url)
                    .header("Authorization", "Bearer " + repository.getAccessToken())
                    .header("Accept", "application/vnd.github.v3.diff")
                    .execute();

            if (response.isOk()) {
                return response.body();
            }
            log.error("Failed to get GitHub diff: {}", response.body());
        } catch (Exception e) {
            log.error("Error getting GitHub diff", e);
        }
        return null;
    }

    private void postGitHubComment(Repository repository, String prNumber, String comment) {
        String baseUrl = getGitHubBaseUrl(repository);
        String url = String.format("%s/repos/%s/issues/%s/comments",
                baseUrl, repository.getFullName(), prNumber);

        try {
            Map<String, Object> body = new HashMap<>();
            body.put("body", comment);

            HttpResponse response = HttpRequest.post(url)
                    .header("Authorization", "Bearer " + repository.getAccessToken())
                    .header("Accept", "application/vnd.github.v3+json")
                    .header("Content-Type", "application/json")
                    .body(JSON.toJSONString(body))
                    .execute();

            if (!response.isOk()) {
                log.error("Failed to post GitHub comment: {}", response.body());
            }
        } catch (Exception e) {
            log.error("Error posting GitHub comment", e);
        }
    }

    private String getGitHubBaseUrl(Repository repository) {
        return StrUtil.isNotBlank(repository.getApiBaseUrl())
                ? repository.getApiBaseUrl()
                : "https://api.github.com";
    }

    // ==================== Gitee ====================

    private String getGiteeDiff(Repository repository, String prNumber) {
        String baseUrl = getGiteeBaseUrl(repository);
        String url = String.format("%s/repos/%s/pulls/%s",
                baseUrl, repository.getFullName(), prNumber);

        try {
            HttpResponse response = HttpRequest.get(url)
                    .header("Authorization", "token " + repository.getAccessToken())
                    .header("Accept", "application/vnd.gitee.v5.diff")
                    .execute();

            if (response.isOk()) {
                return response.body();
            }
            log.error("Failed to get Gitee diff: {}", response.body());
        } catch (Exception e) {
            log.error("Error getting Gitee diff", e);
        }
        return null;
    }

    private void postGiteeComment(Repository repository, String prNumber, String comment) {
        String baseUrl = getGiteeBaseUrl(repository);
        String url = String.format("%s/repos/%s/pulls/%s/comments",
                baseUrl, repository.getFullName(), prNumber);

        try {
            Map<String, Object> body = new HashMap<>();
            body.put("body", comment);

            HttpResponse response = HttpRequest.post(url)
                    .header("Authorization", "token " + repository.getAccessToken())
                    .header("Content-Type", "application/json")
                    .body(JSON.toJSONString(body))
                    .execute();

            if (!response.isOk()) {
                log.error("Failed to post Gitee comment: {}", response.body());
            }
        } catch (Exception e) {
            log.error("Error posting Gitee comment", e);
        }
    }

    private String getGiteeBaseUrl(Repository repository) {
        return StrUtil.isNotBlank(repository.getApiBaseUrl())
                ? repository.getApiBaseUrl()
                : "https://gitee.com/api/v5";
    }

    // ==================== Utils ====================

    private String encodeProjectPath(String path) {
        return path.replace("/", "%2F");
    }
}
