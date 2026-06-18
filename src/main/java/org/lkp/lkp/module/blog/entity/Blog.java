package org.lkp.lkp.module.blog.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("articles")
public class Blog {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String summary;
    private String url;
    private String publishedAt;
    private Boolean featured;
    private Integer sortOrder;
}
