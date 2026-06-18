# Career CMS

前后端分离的个人求职 CMS。

## 运行方式

1. 初始化数据库：

```bash
mysql -u lkp_site -p lkp_site < src/main/resources/schema.sql
```

2. 启动后端：

```bash
mvn spring-boot:run
```

3. 启动前端：

```bash
cd vue-project
npm install
npm run dev
```

访问 `http://localhost:5173/`，顶部可以在“前台首页”和“后台管理”之间切换。

## 后端接口

- `GET /api/site`：前台聚合数据
- `POST /api/admin/login`：管理员登录
- `PUT /api/admin/site`：保存站点资料、技能、经历、联系方式
- `GET/POST/PUT/DELETE /api/admin/projects`：项目管理
- `GET/POST/PUT/DELETE /api/admin/blogs`：文章管理
- `GET/POST /api/admin/files`：文件列表与上传
- `GET /resume`：简历下载

## 说明

- 后端只提供 API 和上传资源，不再托管 HTML 页面。
- Vue 是正式前端，`node_modules/` 和 `dist/` 都是生成目录，不提交；如果项目打开卡顿，优先确认这两个目录没有被提交或被 IDE 索引。
- MySQL 连接使用 `spring.datasource`，数据访问使用 MyBatis/MyBatis-Plus。
