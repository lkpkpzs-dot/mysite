package org.lkp.lkp.module.project.service;

import org.lkp.lkp.module.project.dto.ProjectDTO;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 作品集项目管理业务服务接口。
 */
public interface ProjectService {
    /**
     * 获取公开的项目列表。
     *
     * @return 项目列表
     */
    List<ProjectDTO> publicList();

    /**
     * 获取项目列表（需登录）。
     *
     * @param session HTTP会话
     * @return 项目列表
     */
    List<ProjectDTO> list(HttpSession session);

    /**
     * 获取项目详情。
     *
     * @param id      项目ID
     * @param session HTTP会话
     * @return 项目详情
     */
    ProjectDTO get(Long id, HttpSession session);

    /**
     * 创建项目。
     *
     * @param dto     项目数据
     * @param session HTTP会话
     * @return 创建后的项目
     */
    ProjectDTO create(ProjectDTO dto, HttpSession session);

    /**
     * 更新项目。
     *
     * @param id      项目ID
     * @param dto     项目数据
     * @param session HTTP会话
     * @return 更新后的项目
     */
    ProjectDTO update(Long id, ProjectDTO dto, HttpSession session);

    /**
     * 删除项目。
     *
     * @param id      项目ID
     * @param session HTTP会话
     */
    void delete(Long id, HttpSession session);

    /**
     * 替换所有项目。
     *
     * @param projects 项目列表
     */
    void replaceAll(List<ProjectDTO> projects);
}
