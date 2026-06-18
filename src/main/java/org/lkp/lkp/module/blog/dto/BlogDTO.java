package org.lkp.lkp.module.blog.dto;

import lombok.Data;

/**
 * Blog/article transfer object used by API responses and requests.
 */
@Data
public class BlogDTO {
    private Long id;
    private String title;
    private String summary;
    private String url;
    private String publishedAt;
    private Boolean featured;
    private Integer sortOrder;
}
