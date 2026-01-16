package com.koi.review.controller;

import com.koi.review.service.WebhookService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Webhook 接收 Controller
 */
@Slf4j
@RestController
@RequestMapping("/api/webhook")
@RequiredArgsConstructor
public class WebhookController {

    private final WebhookService webhookService;

    /**
     * 统一 Webhook 入口，根据仓库配置的平台自动识别
     */
    @PostMapping("/{repositoryId}")
    public String handleWebhook(@PathVariable Long repositoryId,
            HttpServletRequest request,
            @RequestBody Map<String, Object> payload) {
        log.info("Received webhook for repository: {}", repositoryId);
        webhookService.handleWebhook(repositoryId, request, payload);
        return "OK";
    }
}
