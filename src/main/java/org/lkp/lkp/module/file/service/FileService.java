package org.lkp.lkp.module.file.service;

import org.lkp.lkp.module.file.dto.FileDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 文件上传、列表和简历下载业务服务接口。
 */
public interface FileService {
    /**
     * 获取公开的文件列表。
     *
     * @return 文件列表
     */
    List<FileDTO> publicList();

    /**
     * 获取文件列表（需登录）。
     *
     * @param session HTTP会话
     * @return 文件列表
     */
    List<FileDTO> list(HttpSession session);

    /**
     * 上传文件。
     *
     * @param file    文件
     * @param session HTTP会话
     * @return 上传后的文件信息
     * @throws Exception 上传异常
     */
    FileDTO upload(MultipartFile file, HttpSession session) throws Exception;

    /**
     * 下载简历。
     *
     * @param resumeFileId 简历文件ID
     * @return 简历文件响应
     * @throws Exception 下载异常
     */
    ResponseEntity<?> downloadResume(Long resumeFileId) throws Exception;
}
