package com.koi.review.common;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.Data;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * 分页结果 DTO
 */
@Data
public class PageDTO<T> {

    /**
     * 当前页码
     */
    private Long current;

    /**
     * 每页大小
     */
    private Long size;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 数据列表
     */
    private List<T> records;

    /**
     * 从 MyBatis-Plus Page 转换
     */
    public static <T> PageDTO<T> of(Page<T> page) {
        PageDTO<T> dto = new PageDTO<>();
        dto.setCurrent(page.getCurrent());
        dto.setSize(page.getSize());
        dto.setTotal(page.getTotal());
        dto.setRecords(page.getRecords());
        return dto;
    }

    /**
     * 从 MyBatis-Plus Page 转换（带记录列表）
     */
    public static <T> PageDTO<T> of(long current, long size, long total, List<T> records) {
        PageDTO<T> dto = new PageDTO<>();
        dto.setCurrent(current);
        dto.setSize(size);
        dto.setTotal(total);
        dto.setRecords(records);
        return dto;
    }

    public static <T> PageDTO<T> empty(Page<?> page) {
        PageDTO<T> dto = new PageDTO<>();
        dto.setCurrent(page.getCurrent());
        dto.setSize(page.getSize());
        dto.setTotal(page.getTotal());
        dto.setRecords(Collections.emptyList());
        return dto;
    }
}
