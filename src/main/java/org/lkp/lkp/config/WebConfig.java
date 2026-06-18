package org.lkp.lkp.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

/**
 * 用于提供上传文件服务的Web MVC配置。
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Value("${cms.upload-dir:uploads}")
    private String uploadDir; // 上传目录

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String path = Paths.get(uploadDir).toAbsolutePath().normalize().toUri().toString();
        registry.addResourceHandler("/uploads/**").addResourceLocations(path);
    }
}
