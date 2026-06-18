package org.lkp.lkp.module.file.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.lkp.lkp.common.Result;
import org.lkp.lkp.dto.ProfileDTO;
import org.lkp.lkp.module.file.dto.FileDTO;
import org.lkp.lkp.module.file.service.FileService;
import org.lkp.lkp.service.SiteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 文件上传、列表和简历下载端点控制器。
 */
@Api(tags = "文件管理")
@RestController
public class FileController {
    private final FileService fileService; // 文件服务
    private final SiteService siteService; // 站点服务

    public FileController(FileService fileService, SiteService siteService) {
        this.fileService = fileService;
        this.siteService = siteService;
    }

    /**
     * 获取文件列表。
     *
     * @param session HTTP会话
     * @return 文件列表
     */
    @ApiOperation("获取文件列表")
    @GetMapping("/api/admin/files")
    public Result<List<FileDTO>> files(HttpSession session) {
        return Result.success(fileService.list(session));
    }

    /**
     * 上传文件。
     *
     * @param file    文件
     * @param session HTTP会话
     * @return 上传后的文件信息
     * @throws Exception 上传异常
     */
    @ApiOperation("上传文件")
    @PostMapping("/api/admin/files")
    public Result<FileDTO> upload(@RequestParam("file") MultipartFile file, HttpSession session) throws Exception {
        return Result.success("上传成功", fileService.upload(file, session));
    }

    /**
     * 下载简历。
     *
     * @return 简历文件响应
     * @throws Exception 下载异常
     */
    @ApiOperation("下载简历")
    @GetMapping("/resume")
    public ResponseEntity<?> resume() throws Exception {
        ProfileDTO profile = siteService.getSite().getProfile();
        Long resumeFileId = profile == null ? null : profile.getResumeFileId();
        return fileService.downloadResume(resumeFileId);
    }
}
