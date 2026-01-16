package com.koi.review.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Git 平台枚举
 */
@Getter
@AllArgsConstructor
public enum GitPlatform {

    GITLAB("gitlab", "GitLab"),
    GITHUB("github", "GitHub"),
    GITEE("gitee", "Gitee");

    private final String code;
    private final String desc;

    public static GitPlatform fromCode(String code) {
        for (GitPlatform platform : values()) {
            if (platform.getCode().equalsIgnoreCase(code)) {
                return platform;
            }
        }
        return null;
    }
}
