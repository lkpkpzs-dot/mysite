package org.lkp.lkp.dto;

import lombok.Data;

/**
 * Work, study, or project experience item for the public site.
 */
@Data
public class ExperienceDTO {
    private Long id;
    private String title;
    private String organization;
    private String periodText;
    private String description;
    private Integer sortOrder;
}
