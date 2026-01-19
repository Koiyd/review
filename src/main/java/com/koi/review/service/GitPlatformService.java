package com.koi.review.service;

import com.koi.review.entity.po.Repository;

/**
 * Git 平台 Service（获取 diff、发送评论）
 */
public interface GitPlatformService {

    /**
     * 获取 MR/PR 的代码差异
     */
    String getDiff(Repository repository, String mrIid);

    /**
     * 发送评论到 MR/PR
     */
    void postComment(Repository repository, String mrIid, String comment);
}
