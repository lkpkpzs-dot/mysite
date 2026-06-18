package org.lkp.lkp.module.auth.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.lkp.lkp.common.Result;
import org.lkp.lkp.module.auth.dto.LoginRequest;
import org.lkp.lkp.module.auth.dto.LoginResponse;
import org.lkp.lkp.module.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 管理员认证端点控制器。
 */
@Api(tags = "管理员认证")
@RestController
@RequestMapping("/api/admin")
public class AuthController {
    private final AuthService authService; // 认证服务

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * 管理员登录。
     *
     * @param request 登录请求
     * @param session HTTP会话
     * @return 登录响应
     */
    @ApiOperation("管理员登录")
    @PostMapping("/login")
    public Result<LoginResponse> login(@RequestBody LoginRequest request, HttpSession session) {
        return Result.success("登录成功", authService.login(request, session));
    }

    /**
     * 管理员登出。
     *
     * @param session HTTP会话
     * @return 登出响应
     */
    @ApiOperation("管理员登出")
    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        authService.logout(session);
        return Result.success("已退出", null);
    }

    /**
     * 获取当前登录管理员信息。
     *
     * @param session HTTP会话
     * @return 当前管理员信息
     */
    @ApiOperation("获取当前管理员信息")
    @GetMapping("/me")
    public Result<LoginResponse> me(HttpSession session) {
        return Result.success(authService.currentAdmin(session));
    }
}
