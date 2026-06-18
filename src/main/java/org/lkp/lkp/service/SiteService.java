package org.lkp.lkp.service;

import org.lkp.lkp.dto.SiteContentDTO;

import javax.servlet.http.HttpSession;

/**
 * 公共站点内容聚合业务服务接口。
 */
public interface SiteService {

    /**
     * 获取站点聚合内容。
     *
     * @return 站点内容DTO
     */
    SiteContentDTO getSite();

    /**
     * 保存站点内容。
     *
     * @param content 站点内容
     * @param session HTTP会话
     * @return 保存后的站点内容
     */
    SiteContentDTO saveSite(SiteContentDTO content, HttpSession session);
}
