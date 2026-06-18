package org.lkp.lkp.dto;

import lombok.Data;

/**
 * 公开职业站点上显示的个人资料数据。
 */
@Data
public class ProfileDTO {
    private Long id; // 资料ID
    private String fullName; // 全名
    private String title; // 职位
    private String location; // 位置
    private String summary; // 个人简介
    private String email; // 邮箱
    private String phone; // 电话
    private String githubUrl; // GitHub链接
    private String linkedinUrl; // LinkedIn链接
    private Long avatarFileId; // 头像文件ID
    private Long resumeFileId; // 简历文件ID
}
