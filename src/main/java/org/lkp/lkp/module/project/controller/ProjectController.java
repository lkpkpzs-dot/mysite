package org.lkp.lkp.module.project.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.lkp.lkp.common.Result;
import org.lkp.lkp.module.project.dto.ProjectDTO;
import org.lkp.lkp.module.project.service.ProjectService;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 作品集项目CRUD端点控制器。
 */
@Api(tags = "项目管理")
@RestController
@RequestMapping("/api/admin/projects")
public class ProjectController {
    private final ProjectService projectService; // 项目服务

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /**
     * 获取项目列表。
     *
     * @param session HTTP会话
     * @return 项目列表
     */
    @ApiOperation("获取项目列表")
    @GetMapping
    public Result<List<ProjectDTO>> list(HttpSession session) {
        return Result.success(projectService.list(session));
    }

    /**
     * 创建项目。
     *
     * @param project 项目数据
     * @param session HTTP会话
     * @return 创建后的项目
     */
    @ApiOperation("创建项目")
    @PostMapping
    public Result<ProjectDTO> create(@RequestBody ProjectDTO project, HttpSession session) {
        return Result.success("创建成功", projectService.create(project, session));
    }

    /**
     * 更新项目。
     *
     * @param id      项目ID
     * @param project 项目数据
     * @param session HTTP会话
     * @return 更新后的项目
     */
    @ApiOperation("更新项目")
    @PutMapping("/{id}")
    public Result<ProjectDTO> update(@ApiParam("项目ID") @PathVariable Long id, @RequestBody ProjectDTO project, HttpSession session) {
        return Result.success("更新成功", projectService.update(id, project, session));
    }

    /**
     * 删除项目。
     *
     * @param id      项目ID
     * @param session HTTP会话
     * @return 删除响应
     */
    @ApiOperation("删除项目")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@ApiParam("项目ID") @PathVariable Long id, HttpSession session) {
        projectService.delete(id, session);
        return Result.success("删除成功", null);
    }
}
