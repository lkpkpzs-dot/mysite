package org.lkp.lkp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("profile")
public class Profile {
    @TableId(type = IdType.INPUT)
    private Long id;
    private String fullName;
    private String title;
    private String location;
    private String summary;
    private String email;
    private String phone;
    private String githubUrl;
    private String linkedinUrl;
    private Long avatarFileId;
    private Long resumeFileId;
    private LocalDateTime updatedAt;
}
