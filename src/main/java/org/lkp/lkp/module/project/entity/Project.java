package org.lkp.lkp.module.project.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("projects")
public class Project {
    @TableId(type = IdType.AUTO)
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
