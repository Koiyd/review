package com.koi.review.service;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Map;

/**
 * Webhook 处理 Service
 */
public interface WebhookService {

    /**
     * 统一处理 Webhook（根据仓库配置的平台自动识别）
     */
    void handleWebhook(Long repositoryId, HttpServletRequest request, Map<String, Object> payload);
}
