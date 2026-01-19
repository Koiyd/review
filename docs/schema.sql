-- ============================================
-- AI Code Review System - Database Schema
-- Version: 1.0
-- ============================================

-- -------------------------------------------
-- 1. AI 模型配置表
-- 管理多个 AI 服务提供商和 API Key
-- -------------------------------------------
CREATE TABLE ai_model (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL COMMENT '配置名称，如：OpenAI-GPT4',
    provider VARCHAR(50) NOT NULL COMMENT '服务提供商：openai/azure/ollama/deepseek/custom',
    model_name VARCHAR(100) NOT NULL COMMENT '模型名称，如：gpt-4o, deepseek-chat',
    api_key VARCHAR(500) COMMENT 'API Key（加密存储）',
    base_url VARCHAR(255) COMMENT 'API 基础URL，用于自定义端点',
    max_tokens INT DEFAULT 4096 COMMENT '最大 token 数',
    temperature INT DEFAULT 1 COMMENT '温度参数',
    is_default TINYINT(1) DEFAULT 0 COMMENT '是否为默认配置',
    deleted TINYINT(1) DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    INDEX idx_provider (provider),
    INDEX idx_deleted (deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI 模型配置表';

-- -------------------------------------------
-- 2. Git 仓库表
-- 支持 GitLab/GitHub/Gitee 多平台
-- -------------------------------------------
CREATE TABLE repository (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL COMMENT '仓库名称',
    full_name VARCHAR(500) NOT NULL COMMENT '完整仓库路径，如：owner/repo',
    git_url VARCHAR(500) NOT NULL COMMENT '仓库 Git URL',
    platform VARCHAR(20) NOT NULL COMMENT 'Git 平台：gitlab/github/gitee',
    access_token VARCHAR(500) COMMENT '访问令牌（加密存储）',
    webhook_secret VARCHAR(200) COMMENT 'Webhook 密钥',
    api_base_url VARCHAR(255) COMMENT '平台 API 基础URL（自托管时使用）',
    ai_model_id BIGINT COMMENT '使用的 AI 模型配置ID',
    enabled TINYINT(1) DEFAULT 1 COMMENT '是否启用审查',
    deleted TINYINT(1) DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    UNIQUE KEY uk_platform_fullname (platform, full_name),
    INDEX idx_platform (platform),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (ai_model_id) REFERENCES ai_model(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Git 仓库表';

-- -------------------------------------------
-- 3. Prompt 模板表
-- 方案A：分类标签式
-- -------------------------------------------
CREATE TABLE prompt_template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL COMMENT '模板名称',
    type VARCHAR(50) NOT NULL COMMENT '模板类型：security/performance/style/bug/custom',
    content TEXT NOT NULL COMMENT 'Prompt 内容',
    description VARCHAR(500) COMMENT '模板描述',
    language VARCHAR(50) COMMENT '适用语言，NULL 表示通用',
    is_system TINYINT(1) DEFAULT 0 COMMENT '是否为系统预置模板',
    deleted TINYINT(1) DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    INDEX idx_type (type),
    INDEX idx_language (language),
    INDEX idx_deleted (deleted)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Prompt 模板表';

-- -------------------------------------------
-- 4. 仓库-Prompt 关联表
-- 
-- -------------------------------------------
CREATE TABLE `repository_prompt` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID',
    `repository_id` BIGINT NOT NULL COMMENT '仓库ID',
    `from_prompt_id` BIGINT NOT NULL COMMENT '当前模板ID（prompt_template.id）',
    `to_prompt_id` BIGINT DEFAULT NULL COMMENT '后置模板ID（prompt_template.id），NULL表示结束节点',
    `node_type` TINYINT NOT NULL DEFAULT 1 COMMENT '节点类型：0-入口, 1-中间, 2-结束',
    `enabled` TINYINT NOT NULL DEFAULT 1 COMMENT '是否启用：0-禁用, 1-启用',
    `deleted` TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除, 1-已删除',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    INDEX `idx_repository_id` (`repository_id`),
    INDEX `idx_from_prompt` (`from_prompt_id`),
    INDEX `idx_to_prompt` (`to_prompt_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='仓库-Prompt依赖关系表';

-- -------------------------------------------
-- 5. 审查记录表
-- 记录每次 MR 审查的状态和结果
-- status: 0-待处理, 1-审查中, 2-已完成, 3-失败
-- -------------------------------------------
CREATE TABLE review_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    repository_id BIGINT NOT NULL COMMENT '仓库ID',
    mr_id VARCHAR(100) NOT NULL COMMENT 'MR/PR ID',
    mr_iid VARCHAR(100) COMMENT 'MR IID（GitLab 特有）',
    mr_title VARCHAR(500) COMMENT 'MR 标题',
    mr_url VARCHAR(500) COMMENT 'MR URL',
    source_branch VARCHAR(200) COMMENT '源分支',
    target_branch VARCHAR(200) COMMENT '目标分支',
    author_name VARCHAR(200) COMMENT '作者名称',
    author_email VARCHAR(200) COMMENT '作者邮箱',
    status TINYINT DEFAULT 0 COMMENT '状态：0-待处理, 1-审查中, 2-已完成, 3-失败',
    ai_model_id BIGINT COMMENT '使用的 AI 模型配置ID',
    diff_content LONGTEXT COMMENT '代码差异内容',
    review_result LONGTEXT COMMENT '审查结果',
    error_message TEXT COMMENT '错误信息',
    retry_count INT DEFAULT 0 COMMENT '重试次数',
    comment_posted TINYINT(1) DEFAULT 0 COMMENT '评论是否已发送',
    email_sent TINYINT(1) DEFAULT 0 COMMENT '邮件是否已发送',
    deleted TINYINT(1) DEFAULT 0 COMMENT '逻辑删除：0-未删除，1-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    start_time DATETIME COMMENT '开始审查时间',
    complete_time DATETIME COMMENT '完成时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    
    INDEX idx_repository (repository_id),
    INDEX idx_status (status),
    INDEX idx_create_time (create_time),
    INDEX idx_mr_id (repository_id, mr_id),
    INDEX idx_deleted (deleted),
    FOREIGN KEY (repository_id) REFERENCES repository(id) ON DELETE CASCADE,
    FOREIGN KEY (ai_model_id) REFERENCES ai_model(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审查记录表';

-- ============================================
-- 初始数据
-- ============================================

-- 插入默认 Prompt 模板
INSERT INTO prompt_template (name, type, content, description, is_system) VALUES
('通用代码审查', 'general', '你是一位资深的代码审查专家。请审查以下代码变更，关注：\n1. 代码质量和可读性\n2. 潜在的 Bug\n3. 最佳实践\n\n请用中文回复，对每个问题指出文件路径和行号。', '通用代码审查模板', 1),
('安全审查', 'security', '你是一位安全专家。请审查以下代码变更，重点关注：\n1. SQL 注入风险\n2. XSS 漏洞\n3. 敏感信息泄露\n4. 认证授权问题\n5. 其他安全隐患\n\n请用中文回复，标记严重程度（critical/warning）。', '安全审查模板', 1),
('性能审查', 'performance', '你是一位性能优化专家。请审查以下代码变更，关注：\n1. 时间复杂度问题\n2. 内存泄漏风险\n3. 数据库查询优化\n4. 缓存使用建议\n\n请用中文回复。', '性能审查模板', 1),
('代码规范审查', 'style', '你是一位代码规范专家。请审查以下代码变更，关注：\n1. 命名规范\n2. 代码格式\n3. 注释完整性\n4. 函数/方法长度\n\n请用中文回复。', '代码规范审查模板', 1);
