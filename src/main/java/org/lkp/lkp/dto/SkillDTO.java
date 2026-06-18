package org.lkp.lkp.dto;

import lombok.Data;

/**
 * 公开技能部分显示的技能项。
 */
@Data
public class SkillDTO {
    private Long id; // 技能ID
    private String name; // 技能名称
    private String category; // 技能分类
    private String levelText; // 技能水平描述
    private Integer sortOrder; // 排序顺序
}
