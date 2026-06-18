package org.lkp.lkp.module.auth.service;

import org.lkp.lkp.module.auth.dto.LoginRequest;
import org.lkp.lkp.module.auth.dto.LoginResponse;

import javax.servlet.http.HttpSession;

/**
 * 管理员认证业务服务接口。
 */
public interface AuthService {
    /**
     * 管理员登录。
     *
     * @param request 登录请求
     * @param session HTTP会话
     * @return 登录响应
     */
    LoginResponse login(LoginRequest request, HttpSession session);

    /**
     * 管理员登出。
     *
     * @param session HTTP会话
     */
    void logout(HttpSession session);

    /**
     * 获取当前登录管理员信息。
     *
     * @param session HTTP会话
     * @return 当前管理员信息
     */
    LoginResponse currentAdmin(HttpSession session);

    /**
     * 检查是否已登录。
     *
     * @param session HTTP会话
     * @return 是否已登录
     */
    boolean isLoggedIn(HttpSession session);

    /**
     * 要求已登录，未登录则抛出异常。
     *
     * @param session HTTP会话
     */
    void requireLogin(HttpSession session);
}
