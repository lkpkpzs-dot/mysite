package org.lkp.lkp.module.project.dto;

import lombok.Data;

/**
 * Project transfer object used by API responses and requests.
 */
@Data
public class ProjectDTO {
    private Long id;
    private String name;
    private String roleText;
    private String summary;
    private String techStack;
    private String repoUrl;
    private String demoUrl;
    private Long imageFileId;
    private Boolean featured;
    private Integer sortOrder;
}
