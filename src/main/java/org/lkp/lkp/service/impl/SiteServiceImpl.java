package org.lkp.lkp.service.impl;

import org.lkp.lkp.dto.SiteContentDTO;
import org.lkp.lkp.mapper.SiteMapper;
import org.lkp.lkp.module.blog.service.BlogService;
import org.lkp.lkp.module.file.service.FileService;
import org.lkp.lkp.module.auth.service.AuthService;
import org.lkp.lkp.module.project.service.ProjectService;
import org.lkp.lkp.service.SiteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

/**
 * 公共职业站点内容聚合和保存服务实现类。
 */
@Service
public class SiteServiceImpl implements SiteService {
    private final SiteMapper siteMapper;         // 站点数据映射器
    private final ProjectService projectService; // 项目服务
    private final BlogService blogService;       // 博客服务
    private final FileService fileService;       // 文件服务
    private final AuthService authService;       // 认证服务

    public SiteServiceImpl(SiteMapper siteMapper, ProjectService projectService, BlogService blogService, FileService fileService, AuthService authService) {
        this.siteMapper = siteMapper;
        this.projectService = projectService;
        this.blogService = blogService;
        this.fileService = fileService;
        this.authService = authService;
    }

    /**
     * 获取站点聚合内容。
     *
     * @return 站点内容DTO
     */
    @Override
    public SiteContentDTO getSite() {
        SiteContentDTO content = new SiteContentDTO();
        content.setProfile(siteMapper.selectProfile());       // 获取个人资料
        content.setSkills(siteMapper.selectSkills());         // 获取技能列表
        content.setProjects(projectService.publicList());     // 获取公开项目列表
        content.setExperiences(siteMapper.selectExperiences());// 获取经历列表
        content.setArticles(blogService.publicList());        // 获取公开文章列表
        content.setContacts(siteMapper.selectContacts());     // 获取联系方式列表
        content.setFiles(fileService.publicList());           // 获取公开文件列表
        return content;
    }

    /**
     * 保存站点内容。
     *
     * @param content 站点内容
     * @param session HTTP会话
     * @return 保存后的站点内容
     */
    @Override
    @Transactional
    public SiteContentDTO saveSite(SiteContentDTO content, HttpSession session) {
        authService.requireLogin(session);                                      // 验证登录状态
        siteMapper.upsertProfile(content.getProfile());                         // 更新个人资料
        replaceSkills(content.getSkills());                                      // 替换技能列表
        projectService.replaceAll(content.getProjects());                       // 替换所有项目
        replaceExperiences(content.getExperiences());                            // 替换经历列表
        blogService.replaceAll(content.getArticles());                          // 替换所有文章
        replaceContacts(content.getContacts());                                  // 替换联系方式列表
        return getSite();
    }

    private void replaceSkills(List<org.lkp.lkp.dto.SkillDTO> skills) {
        siteMapper.deleteSkills();
        for (org.lkp.lkp.dto.SkillDTO skill : skills == null ? new ArrayList<org.lkp.lkp.dto.SkillDTO>() : skills) {
            siteMapper.insertSkill(skill);
        }
    }

    private void replaceExperiences(List<org.lkp.lkp.dto.ExperienceDTO> experiences) {
        siteMapper.deleteExperiences();
        for (org.lkp.lkp.dto.ExperienceDTO experience : experiences == null ? new ArrayList<org.lkp.lkp.dto.ExperienceDTO>() : experiences) {
            siteMapper.insertExperience(experience);
        }
    }

    private void replaceContacts(List<org.lkp.lkp.dto.ContactDTO> contacts) {
        siteMapper.deleteContacts();
        for (org.lkp.lkp.dto.ContactDTO contact : contacts == null ? new ArrayList<org.lkp.lkp.dto.ContactDTO>() : contacts) {
            siteMapper.insertContact(contact);
        }
    }
}
