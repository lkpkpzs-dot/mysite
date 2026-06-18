package org.lkp.lkp.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.lkp.lkp.module.blog.dto.BlogDTO;
import org.lkp.lkp.module.file.dto.FileDTO;
import org.lkp.lkp.module.project.dto.ProjectDTO;

import java.util.ArrayList;
import java.util.List;

/**
 * 聚合的公共站点内容响应DTO。
 */
@ApiModel(description = "站点聚合内容")
public class SiteContentDTO {
    @ApiModelProperty("个人资料")
    private ProfileDTO profile;
    @ApiModelProperty("技能列表")
    private List<SkillDTO> skills = new ArrayList<>();
    @ApiModelProperty("项目列表")
    private List<ProjectDTO> projects = new ArrayList<>();
    @ApiModelProperty("经历列表")
    private List<ExperienceDTO> experiences = new ArrayList<>();
    @ApiModelProperty("文章列表")
    private List<BlogDTO> articles = new ArrayList<>();
    @ApiModelProperty("联系方式列表")
    private List<ContactDTO> contacts = new ArrayList<>();
    @ApiModelProperty("文件列表")
    private List<FileDTO> files = new ArrayList<>();

    public ProfileDTO getProfile() { return profile; }
    public void setProfile(ProfileDTO profile) { this.profile = profile; }
    public List<SkillDTO> getSkills() { return skills; }
    public void setSkills(List<SkillDTO> skills) { this.skills = skills; }
    public List<ProjectDTO> getProjects() { return projects; }
    public void setProjects(List<ProjectDTO> projects) { this.projects = projects; }
    public List<ExperienceDTO> getExperiences() { return experiences; }
    public void setExperiences(List<ExperienceDTO> experiences) { this.experiences = experiences; }
    public List<BlogDTO> getArticles() { return articles; }
    public void setArticles(List<BlogDTO> articles) { this.articles = articles; }
    public List<ContactDTO> getContacts() { return contacts; }
    public void setContacts(List<ContactDTO> contacts) { this.contacts = contacts; }
    public List<FileDTO> getFiles() { return files; }
    public void setFiles(List<FileDTO> files) { this.files = files; }
}
