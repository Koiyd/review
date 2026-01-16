package com.koi.review.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.koi.review.entity.Repository;
import com.koi.review.service.RepositoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * Git 仓库 Controller
 */
@RestController
@RequestMapping("/api/repositories")
@RequiredArgsConstructor
public class RepositoryController {

    private final RepositoryService repositoryService;

    /**
     * 分页查询
     */
    @GetMapping
    public Page<Repository> page(@RequestParam(defaultValue = "1") Integer current,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String platform) {
        return repositoryService.page(current, size, name, platform);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public Repository getById(@PathVariable Long id) {
        return repositoryService.getById(id);
    }

    /**
     * 新增
     */
    @PostMapping
    public Long save(@RequestBody Repository repository) {
        return repositoryService.saveRepository(repository);
    }

    /**
     * 修改
     */
    @PutMapping("/{id}")
    public Boolean update(@PathVariable Long id, @RequestBody Repository repository) {
        repository.setId(id);
        return repositoryService.updateById(repository);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return repositoryService.removeById(id);
    }

    /**
     * 启用/禁用
     */
    @PutMapping("/{id}/toggle")
    public Boolean toggle(@PathVariable Long id) {
        return repositoryService.toggle(id);
    }
}
