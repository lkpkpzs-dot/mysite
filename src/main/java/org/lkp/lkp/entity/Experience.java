package org.lkp.lkp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("experiences")
public class Experience {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String organization;
    private String periodText;
    private String description;
    private Integer sortOrder;
}
