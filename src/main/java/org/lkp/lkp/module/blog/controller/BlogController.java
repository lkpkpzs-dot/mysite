package org.lkp.lkp.module.blog.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.lkp.lkp.common.Result;
import org.lkp.lkp.module.blog.dto.BlogDTO;
import org.lkp.lkp.module.blog.service.BlogService;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 博客/文章CRUD端点控制器。
 */
@Api(tags = "博客文章管理")
@RestController
@RequestMapping("/api/admin/blogs")
public class BlogController {
    private final BlogService blogService; // 博客服务

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    /**
     * 获取博客列表。
     *
     * @param session HTTP会话
     * @return 博客列表
     */
    @ApiOperation("获取博客列表")
    @GetMapping
    public Result<List<BlogDTO>> list(HttpSession session) {
        return Result.success(blogService.list(session));
    }

    /**
     * 创建博客。
     *
     * @param blog    博客数据
     * @param session HTTP会话
     * @return 创建后的博客
     */
    @ApiOperation("创建博客")
    @PostMapping
    public Result<BlogDTO> create(@RequestBody BlogDTO blog, HttpSession session) {
        return Result.success("创建成功", blogService.create(blog, session));
    }

    /**
     * 更新博客。
     *
     * @param id      博客ID
     * @param blog    博客数据
     * @param session HTTP会话
     * @return 更新后的博客
     */
    @ApiOperation("更新博客")
    @PutMapping("/{id}")
    public Result<BlogDTO> update(@ApiParam("博客ID") @PathVariable Long id, @RequestBody BlogDTO blog, HttpSession session) {
        return Result.success("更新成功", blogService.update(id, blog, session));
    }

    /**
     * 删除博客。
     *
     * @param id      博客ID
     * @param session HTTP会话
     * @return 删除响应
     */
    @ApiOperation("删除博客")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@ApiParam("博客ID") @PathVariable Long id, HttpSession session) {
        blogService.delete(id, session);
        return Result.success("删除成功", null);
    }
}
