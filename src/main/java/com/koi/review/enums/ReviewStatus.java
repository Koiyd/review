package com.koi.review.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 审查状态枚举
 */
@Getter
@AllArgsConstructor
public enum ReviewStatus {

    PENDING(0, "待处理"),
    REVIEWING(1, "审查中"),
    COMPLETED(2, "已完成"),
    FAILED(3, "失败");

    private final Integer code;
    private final String desc;

    public static ReviewStatus fromCode(Integer code) {
        for (ReviewStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return PENDING;
    }

    public static String getDescByCode(Integer code) {
        for (ReviewStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status.getDesc();
            }
        }
        return PENDING.getDesc();
    }
}
