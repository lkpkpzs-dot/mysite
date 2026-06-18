package org.lkp.lkp.module.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.lkp.lkp.common.BizException;
import org.lkp.lkp.module.blog.dto.BlogDTO;
import org.lkp.lkp.module.blog.entity.Blog;
import org.lkp.lkp.module.blog.mapper.BlogMapper;
import org.lkp.lkp.module.blog.service.BlogService;
import org.lkp.lkp.module.auth.service.AuthService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Service
public class BlogServiceImpl implements BlogService {
    private final BlogMapper blogMapper;
    private final AuthService authService;

    public BlogServiceImpl(BlogMapper blogMapper, AuthService authService) {
        this.blogMapper = blogMapper;
        this.authService = authService;
    }

    @Override
    public List<BlogDTO> publicList() {
        List<BlogDTO> results = new ArrayList<>();
        LambdaQueryWrapper<Blog> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Blog::getSortOrder).orderByAsc(Blog::getId);
        for (Blog blog : blogMapper.selectList(wrapper)) {
            results.add(toDTO(blog));
        }
        return results;
    }

    public List<BlogDTO> list(HttpSession session) {
        authService.requireLogin(session);
        return publicList();
    }

    @Override
    public BlogDTO get(Long id, HttpSession session) {
        authService.requireLogin(session);
        return getPublic(id);
    }

    private BlogDTO getPublic(Long id) {
        Blog blog = blogMapper.selectById(id);
        if (blog == null) {
            throw new BizException(404, "文章不存在");
        }
        return toDTO(blog);
    }

    @Override
    public BlogDTO create(BlogDTO dto, HttpSession session) {
        authService.requireLogin(session);
        Blog blog = toEntity(dto);
        blogMapper.insert(blog);
        return getPublic(blog.getId());
    }

    @Override
    public BlogDTO update(Long id, BlogDTO dto, HttpSession session) {
        authService.requireLogin(session);
        getPublic(id);
        Blog blog = toEntity(dto);
        blog.setId(id);
        blogMapper.updateById(blog);
        return getPublic(id);
    }

    @Override
    public void delete(Long id, HttpSession session) {
        authService.requireLogin(session);
        blogMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void replaceAll(List<BlogDTO> blogs) {
        List<Blog> entities = new ArrayList<>();
        if (blogs != null) {
            for (BlogDTO blog : blogs) {
                entities.add(toEntity(blog));
            }
        }
        blogMapper.delete(null);
        for (Blog entity : entities) {
            blogMapper.insert(entity);
        }
    }

    private BlogDTO toDTO(Blog blog) {
        BlogDTO dto = new BlogDTO();
        dto.setId(blog.getId());
        dto.setTitle(blog.getTitle());
        dto.setSummary(blog.getSummary());
        dto.setUrl(blog.getUrl());
        dto.setPublishedAt(blog.getPublishedAt());
        dto.setFeatured(blog.getFeatured());
        dto.setSortOrder(blog.getSortOrder());
        return dto;
    }

    private Blog toEntity(BlogDTO dto) {
        Blog blog = new Blog();
        blog.setId(dto.getId());
        blog.setTitle(dto.getTitle());
        blog.setSummary(dto.getSummary());
        blog.setUrl(dto.getUrl());
        blog.setPublishedAt(dto.getPublishedAt());
        blog.setFeatured(dto.getFeatured());
        blog.setSortOrder(dto.getSortOrder());
        return blog;
    }
}
