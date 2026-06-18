package org.lkp.lkp.module.auth.service.impl;

import org.lkp.lkp.common.BizException;
import org.lkp.lkp.module.auth.dto.LoginRequest;
import org.lkp.lkp.module.auth.dto.LoginResponse;
import org.lkp.lkp.module.auth.entity.AdminUser;
import org.lkp.lkp.module.auth.mapper.AuthMapper;
import org.lkp.lkp.module.auth.service.AuthService;
import org.lkp.lkp.util.PasswordUtil;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;

/**
 * 管理员认证服务默认实现。
 */
@Service
public class AuthServiceImpl implements AuthService {
    private static final String ADMIN_SESSION_KEY = "CMS_ADMIN"; // 管理员会话键

    private final AuthMapper authMapper; // 认证数据映射器

    public AuthServiceImpl(AuthMapper authMapper) {
        this.authMapper = authMapper;
    }

    /**
     * 管理员登录。
     *
     * @param request 登录请求
     * @param session HTTP会话
     * @return 登录响应
     */
    @Override
    public LoginResponse login(LoginRequest request, HttpSession session) {
        AdminUser user = authMapper.selectByUsername(request.getUsername());
        if (user == null || !user.getPasswordHash().equals(PasswordUtil.sha256(request.getPassword()))) {
            throw new BizException(401, "用户名或密码不正确");
        }
        session.setAttribute(ADMIN_SESSION_KEY, user.getUsername());
        return new LoginResponse(user.getUsername());
    }

    /**
     * 管理员登出。
     *
     * @param session HTTP会话
     */
    @Override
    public void logout(HttpSession session) {
        session.invalidate();
    }

    /**
     * 获取当前登录管理员信息。
     *
     * @param session HTTP会话
     * @return 当前管理员信息
     */
    @Override
    public LoginResponse currentAdmin(HttpSession session) {
        if (!isLoggedIn(session)) {
            throw new BizException(401, "请先登录");
        }
        return new LoginResponse(String.valueOf(session.getAttribute(ADMIN_SESSION_KEY)));
    }

    /**
     * 检查是否已登录。
     *
     * @param session HTTP会话
     * @return 是否已登录
     */
    @Override
    public boolean isLoggedIn(HttpSession session) {
        return session != null && session.getAttribute(ADMIN_SESSION_KEY) != null;
    }

    /**
     * 要求已登录，未登录则抛出异常。
     *
     * @param session HTTP会话
     */
    @Override
    public void requireLogin(HttpSession session) {
        if (!isLoggedIn(session)) {
            throw new BizException(401, "请先登录");
        }
    }
}
