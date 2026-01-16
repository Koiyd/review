package com.koi.review.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.entity.ReviewRecord;
import com.koi.review.service.ReviewRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 审查记录 Controller
 */
@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewRecordService reviewRecordService;

    /**
     * 分页查询
     */
    @GetMapping
    public Page<ReviewRecord> page(@RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long repositoryId,
            @RequestParam(required = false) Integer status) {
        return reviewRecordService.page(current, size, repositoryId, status);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public ReviewRecord getById(@PathVariable Long id) {
        return reviewRecordService.getById(id);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return reviewRecordService.removeById(id);
    }
}
