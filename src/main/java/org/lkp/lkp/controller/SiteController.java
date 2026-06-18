package org.lkp.lkp.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.lkp.lkp.common.Result;
import org.lkp.lkp.dto.SiteContentDTO;
import org.lkp.lkp.service.SiteService;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 公共站点内容聚合API控制器。
 */
@Api(tags = "站点内容管理")
@RestController
public class SiteController {
    private final SiteService siteService; // 站点服务

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    /**
     * 获取站点聚合内容。
     *
     * @return 站点内容响应
     */
    @ApiOperation("获取站点公开内容")
    @GetMapping("/api/site")
    public Result<SiteContentDTO> site() {
        return Result.success(siteService.getSite());
    }

    /**
     * 保存站点内容。
     *
     * @param site    站点内容
     * @param session HTTP会话
     * @return 保存后的站点内容响应
     */
    @ApiOperation("保存站点内容（需要登录）")
    @PutMapping("/api/admin/site")
    public Result<SiteContentDTO> saveSite(@RequestBody SiteContentDTO site, HttpSession session) {
        return Result.success("保存成功", siteService.saveSite(site, session));
    }
}
