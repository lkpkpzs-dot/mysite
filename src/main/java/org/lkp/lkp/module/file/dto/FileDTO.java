package org.lkp.lkp.module.file.dto;

import lombok.Data;

/**
 * File resource transfer object exposed by APIs.
 */
@Data
public class FileDTO {
    private Long id;
    private String originalName;
    private String storedName;
    private String relativePath;
    private String contentType;
    private Long sizeBytes;
}
