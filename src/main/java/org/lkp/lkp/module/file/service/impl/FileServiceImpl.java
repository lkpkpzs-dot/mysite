package org.lkp.lkp.module.file.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.lkp.lkp.common.BizException;
import org.lkp.lkp.module.auth.service.AuthService;
import org.lkp.lkp.module.file.dto.FileDTO;
import org.lkp.lkp.module.file.entity.FileResource;
import org.lkp.lkp.module.file.mapper.FileMapper;
import org.lkp.lkp.module.file.service.FileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {
    private final FileMapper fileMapper;
    private final AuthService authService;

    @Value("${cms.upload-dir:uploads}")
    private String uploadDir;

    public FileServiceImpl(FileMapper fileMapper, AuthService authService) {
        this.fileMapper = fileMapper;
        this.authService = authService;
    }

    @Override
    public List<FileDTO> publicList() {
        List<FileDTO> results = new ArrayList<>();
        LambdaQueryWrapper<FileResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(FileResource::getId);
        for (FileResource file : fileMapper.selectList(wrapper)) {
            results.add(toDTO(file));
        }
        return results;
    }

    @Override
    public List<FileDTO> list(HttpSession session) {
        authService.requireLogin(session);
        return publicList();
    }

    @Override
    public FileDTO upload(MultipartFile file, HttpSession session) throws Exception {
        authService.requireLogin(session);
        if (file.isEmpty()) {
            throw new BizException(400, "请选择文件");
        }
        String type = file.getContentType() == null ? "" : file.getContentType();
        if (!(type.startsWith("image/") || "application/pdf".equals(type))) {
            throw new BizException(400, "只允许上传图片或 PDF");
        }
        String original = file.getOriginalFilename() == null ? "file" : file.getOriginalFilename();
        String stored = UUID.randomUUID().toString().replace("-", "") + extension(original);
        Path dir = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(dir);
        file.transferTo(dir.resolve(stored).toFile());

        FileResource entity = new FileResource();
        entity.setOriginalName(original);
        entity.setStoredName(stored);
        entity.setRelativePath("/uploads/" + stored);
        entity.setContentType(type);
        entity.setSizeBytes(file.getSize());
        fileMapper.insert(entity);
        return toDTO(fileMapper.selectById(entity.getId()));
    }

    @Override
    public ResponseEntity<?> downloadResume(Long resumeFileId) throws Exception {
        if (resumeFileId == null) {
            return ResponseEntity.status(302).header(HttpHeaders.LOCATION, "/").build();
        }
        FileResource file = fileMapper.selectById(resumeFileId);
        if (file == null) {
            return ResponseEntity.status(302).header(HttpHeaders.LOCATION, "/").build();
        }
        File diskFile = Paths.get(uploadDir).toAbsolutePath().normalize().resolve(file.getStoredName()).toFile();
        String encoded = URLEncoder.encode(file.getOriginalName(), StandardCharsets.UTF_8.name());
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(file.getContentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encoded)
                .body(new FileSystemResource(diskFile));
    }

    private FileDTO toDTO(FileResource file) {
        FileDTO dto = new FileDTO();
        dto.setId(file.getId());
        dto.setOriginalName(file.getOriginalName());
        dto.setStoredName(file.getStoredName());
        dto.setRelativePath(file.getRelativePath());
        dto.setContentType(file.getContentType());
        dto.setSizeBytes(file.getSizeBytes());
        return dto;
    }

    private String extension(String original) {
        int dot = original.lastIndexOf('.');
        if (dot < 0) {
            return "";
        }
        return original.substring(dot).toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9.]", "");
    }
}
