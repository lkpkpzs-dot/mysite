package org.lkp.lkp.module.blog.service;

import org.lkp.lkp.module.blog.dto.BlogDTO;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 博客/文章管理业务服务接口。
 */
public interface BlogService {
    /**
     * 获取公开的博客列表。
     *
     * @return 博客列表
     */
    List<BlogDTO> publicList();

    /**
     * 获取博客列表（需登录）。
     *
     * @param session HTTP会话
     * @return 博客列表
     */
    List<BlogDTO> list(HttpSession session);

    /**
     * 获取博客详情。
     *
     * @param id      博客ID
     * @param session HTTP会话
     * @return 博客详情
     */
    BlogDTO get(Long id, HttpSession session);

    /**
     * 创建博客。
     *
     * @param dto     博客数据
     * @param session HTTP会话
     * @return 创建后的博客
     */
    BlogDTO create(BlogDTO dto, HttpSession session);

    /**
     * 更新博客。
     *
     * @param id      博客ID
     * @param dto     博客数据
     * @param session HTTP会话
     * @return 更新后的博客
     */
    BlogDTO update(Long id, BlogDTO dto, HttpSession session);

    /**
     * 删除博客。
     *
     * @param id      博客ID
     * @param session HTTP会话
     */
    void delete(Long id, HttpSession session);

    /**
     * 替换所有博客。
     *
     * @param blogs 博客列表
     */
    void replaceAll(List<BlogDTO> blogs);
}
