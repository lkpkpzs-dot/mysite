package org.lkp.lkp.module.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.lkp.lkp.common.BizException;
import org.lkp.lkp.module.auth.service.AuthService;
import org.lkp.lkp.module.project.dto.ProjectDTO;
import org.lkp.lkp.module.project.entity.Project;
import org.lkp.lkp.module.project.mapper.ProjectMapper;
import org.lkp.lkp.module.project.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectMapper projectMapper;
    private final AuthService authService;

    public ProjectServiceImpl(ProjectMapper projectMapper, AuthService authService) {
        this.projectMapper = projectMapper;
        this.authService = authService;
    }

    @Override
    public List<ProjectDTO> publicList() {
        List<ProjectDTO> results = new ArrayList<>();
        LambdaQueryWrapper<Project> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Project::getSortOrder).orderByAsc(Project::getId);
        for (Project project : projectMapper.selectList(wrapper)) {
            results.add(toDTO(project));
        }
        return results;
    }

    @Override
    public List<ProjectDTO> list(HttpSession session) {
        authService.requireLogin(session);
        return publicList();
    }

    @Override
    public ProjectDTO get(Long id, HttpSession session) {
        authService.requireLogin(session);
        return getPublic(id);
    }

    private ProjectDTO getPublic(Long id) {
        Project project = projectMapper.selectById(id);
        if (project == null) {
            throw new BizException(404, "项目不存在");
        }
        return toDTO(project);
    }

    @Override
    public ProjectDTO create(ProjectDTO dto, HttpSession session) {
        authService.requireLogin(session);
        Project project = toEntity(dto);
        projectMapper.insert(project);
        return getPublic(project.getId());
    }

    @Override
    public ProjectDTO update(Long id, ProjectDTO dto, HttpSession session) {
        authService.requireLogin(session);
        getPublic(id);
        Project project = toEntity(dto);
        project.setId(id);
        projectMapper.updateById(project);
        return getPublic(id);
    }

    @Override
    public void delete(Long id, HttpSession session) {
        authService.requireLogin(session);
        projectMapper.deleteById(id);
    }

    @Override
    @Transactional
    public void replaceAll(List<ProjectDTO> projects) {
        List<Project> entities = new ArrayList<>();
        if (projects != null) {
            for (ProjectDTO project : projects) {
                entities.add(toEntity(project));
            }
        }
        projectMapper.delete(null);
        for (Project entity : entities) {
            projectMapper.insert(entity);
        }
    }

    private ProjectDTO toDTO(Project project) {
        ProjectDTO dto = new ProjectDTO();
        dto.setId(project.getId());
        dto.setName(project.getName());
        dto.setRoleText(project.getRoleText());
        dto.setSummary(project.getSummary());
        dto.setTechStack(project.getTechStack());
        dto.setRepoUrl(project.getRepoUrl());
        dto.setDemoUrl(project.getDemoUrl());
        dto.setImageFileId(project.getImageFileId());
        dto.setFeatured(project.getFeatured());
        dto.setSortOrder(project.getSortOrder());
        return dto;
    }

    private Project toEntity(ProjectDTO dto) {
        Project project = new Project();
        project.setId(dto.getId());
        project.setName(dto.getName());
        project.setRoleText(dto.getRoleText());
        project.setSummary(dto.getSummary());
        project.setTechStack(dto.getTechStack());
        project.setRepoUrl(dto.getRepoUrl());
        project.setDemoUrl(dto.getDemoUrl());
        project.setImageFileId(dto.getImageFileId());
        project.setFeatured(dto.getFeatured());
        project.setSortOrder(dto.getSortOrder());
        return project;
    }
}
