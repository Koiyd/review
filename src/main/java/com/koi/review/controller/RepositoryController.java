package com.koi.review.controller;

import com.koi.review.application.RepositoryApplication;
import com.koi.review.common.PageDTO;
import com.koi.review.entity.query.RepositoryQuery;
import com.koi.review.entity.dto.RepositorySaveDTO;
import com.koi.review.entity.dto.RepositoryUpdateDTO;
import com.koi.review.entity.vo.RepositoryVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * Git 仓库 Controller
 */
@RestController
@RequestMapping("/api/repositories")
@RequiredArgsConstructor
public class RepositoryController {

    private final RepositoryApplication repositoryApplication;

    /**
     * 分页查询
     */
    @GetMapping
    public PageDTO<RepositoryVO> page(RepositoryQuery query) {
        return repositoryApplication.page(query);
    }

    /**
     * 获取详情
     */
    @GetMapping("/{id}")
    public RepositoryVO getById(@PathVariable Long id) {
        return repositoryApplication.getById(id);
    }

    /**
     * 新增
     */
    @PostMapping
    public Long save(@RequestBody @Valid RepositorySaveDTO dto) {
        return repositoryApplication.save(dto);
    }

    /**
     * 修改
     */
    @PutMapping("/{id}")
    public Boolean update(@PathVariable Long id, @RequestBody @Valid RepositoryUpdateDTO dto) {
        return repositoryApplication.update(id, dto);
    }

    /**
     * 删除
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return repositoryApplication.delete(id);
    }

    /**
     * 启用/禁用
     */
    @PutMapping("/{id}/toggle")
    public Boolean toggle(@PathVariable Long id) {
        return repositoryApplication.toggle(id);
    }
}
