package org.lkp.lkp.dto;

import lombok.Data;

/**
 * Contact method displayed in the footer.
 */
@Data
public class ContactDTO {
    private Long id;
    private String label;
    private String valueText;
    private String url;
    private Integer sortOrder;
}
