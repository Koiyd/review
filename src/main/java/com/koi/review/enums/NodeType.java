package com.koi.review.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 模板节点类型枚举
 */
@Getter
@AllArgsConstructor
public enum NodeType {

    /**
     * 入口节点（执行起点）
     */
    ENTRY(0, "入口"),

    /**
     * 中间节点
     */
    NORMAL(1, "中间"),

    /**
     * 结束节点
     */
    EXIT(2, "结束");

    private final Integer code;
    private final String desc;

    /**
     * 根据code获取枚举
     */
    public static NodeType getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (NodeType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}
