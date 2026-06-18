<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'

interface Result<T> {
  success: boolean
  message: string
  data: T
}

interface Profile {
  fullName?: string
  title?: string
  location?: string
  summary?: string
  email?: string
  phone?: string
  githubUrl?: string
  linkedinUrl?: string
  avatarFileId?: number | null
  resumeFileId?: number | null
}

interface Skill {
  id?: number
  name?: string
  category?: string
  levelText?: string
  sortOrder?: number
}

interface Project {
  id?: number
  name?: string
  roleText?: string
  summary?: string
  techStack?: string
  repoUrl?: string
  demoUrl?: string
  imageFileId?: number | null
  featured?: boolean
  sortOrder?: number
}

interface Blog {
  id?: number
  title?: string
  summary?: string
  url?: string
  publishedAt?: string
  featured?: boolean
  sortOrder?: number
}

interface Experience {
  id?: number
  title?: string
  organization?: string
  periodText?: string
  description?: string
  sortOrder?: number
}

interface Contact {
  id?: number
  label?: string
  valueText?: string
  url?: string
  sortOrder?: number
}

interface FileItem {
  id?: number
  originalName?: string
  storedName?: string
  relativePath?: string
  contentType?: string
  sizeBytes?: number
}

interface SiteContent {
  profile?: Profile
  skills?: Skill[]
  projects?: Project[]
  experiences?: Experience[]
  articles?: Blog[]
  contacts?: Contact[]
  files?: FileItem[]
}

type ViewName = 'home' | 'admin'
type AdminTab = 'profile' | 'projects' | 'blogs' | 'files'

const view = ref<ViewName>('home')
const adminTab = ref<AdminTab>('profile')
const site = ref<SiteContent>(emptySite())
const projects = ref<Project[]>([])
const blogs = ref<Blog[]>([])
const files = ref<FileItem[]>([])
const loading = ref(false)
const message = ref('')
const error = ref('')
const loggedIn = ref(false)
const loginForm = ref({ username: 'admin', password: '' })
const projectForm = ref<Project>({})
const blogForm = ref<Blog>({})
const skillForm = ref<Skill>({})
const experienceForm = ref<Experience>({})
const contactForm = ref<Contact>({})

const profile = computed(() => site.value.profile ?? {})

function emptySite(): SiteContent {
  return {
    profile: {},
    skills: [],
    projects: [],
    experiences: [],
    articles: [],
    contacts: [],
    files: [],
  }
}

async function api<T>(url: string, options: RequestInit = {}): Promise<T> {
  const response = await fetch(url, {
    credentials: 'same-origin',
    headers: options.body instanceof FormData ? undefined : { 'Content-Type': 'application/json' },
    ...options,
  })
  const result = (await response.json()) as Result<T>
  if (!result.success) {
    throw new Error(result.message || '请求失败')
  }
  return result.data
}

async function loadSite() {
  loading.value = true
  error.value = ''
  try {
    site.value = normalizeSite(await api<SiteContent>('/api/site'))
    projects.value = site.value.projects ?? []
    blogs.value = site.value.articles ?? []
    files.value = site.value.files ?? []
  } catch (err) {
    error.value = err instanceof Error ? err.message : '加载失败'
  } finally {
    loading.value = false
  }
}

function normalizeSite(value: SiteContent): SiteContent {
  return {
    ...emptySite(),
    ...value,
    profile: value.profile ?? {},
    skills: value.skills ?? [],
    projects: value.projects ?? [],
    experiences: value.experiences ?? [],
    articles: value.articles ?? [],
    contacts: value.contacts ?? [],
    files: value.files ?? [],
  }
}

async function checkLogin() {
  try {
    await api('/api/admin/me')
    loggedIn.value = true
  } catch {
    loggedIn.value = false
  }
}

async function login() {
  message.value = ''
  error.value = ''
  try {
    await api('/api/admin/login', {
      method: 'POST',
      body: JSON.stringify(loginForm.value),
    })
    loggedIn.value = true
    loginForm.value.password = ''
    await loadAdminData()
    message.value = '登录成功'
  } catch (err) {
    error.value = err instanceof Error ? err.message : '登录失败'
  }
}

async function logout() {
  await api('/api/admin/logout', { method: 'POST', body: JSON.stringify({}) })
  loggedIn.value = false
  message.value = '已退出后台'
}

async function loadAdminData() {
  loading.value = true
  error.value = ''
  try {
    const [siteData, projectData, blogData, fileData] = await Promise.all([
      api<SiteContent>('/api/site'),
      api<Project[]>('/api/admin/projects'),
      api<Blog[]>('/api/admin/blogs'),
      api<FileItem[]>('/api/admin/files'),
    ])
    site.value = normalizeSite(siteData)
    projects.value = projectData
    blogs.value = blogData
    files.value = fileData
  } catch (err) {
    error.value = err instanceof Error ? err.message : '加载失败'
  } finally {
    loading.value = false
  }
}

async function saveSite() {
  error.value = ''
  message.value = ''
  try {
    const payload = {
      ...emptySite(),
      ...site.value,
      projects: projects.value,
      articles: blogs.value,
      files: files.value,
    }
    site.value = await api<SiteContent>('/api/admin/site', {
      method: 'PUT',
      body: JSON.stringify(payload),
    })
    message.value = '站点内容已保存'
    await loadSite()
  } catch (err) {
    error.value = err instanceof Error ? err.message : '保存失败'
  }
}

function addSkill() {
  if (!skillForm.value.name) return
  site.value.skills = [...(site.value.skills ?? []), { ...skillForm.value }]
  skillForm.value = {}
}

function removeSkill(index: number) {
  site.value.skills = (site.value.skills ?? []).filter((_, current) => current !== index)
}

function addExperience() {
  if (!experienceForm.value.title) return
  site.value.experiences = [...(site.value.experiences ?? []), { ...experienceForm.value }]
  experienceForm.value = {}
}

function removeExperience(index: number) {
  site.value.experiences = (site.value.experiences ?? []).filter((_, current) => current !== index)
}

function addContact() {
  if (!contactForm.value.label || !contactForm.value.valueText) return
  site.value.contacts = [...(site.value.contacts ?? []), { ...contactForm.value }]
  contactForm.value = {}
}

function removeContact(index: number) {
  site.value.contacts = (site.value.contacts ?? []).filter((_, current) => current !== index)
}

async function loadProjects() {
  if (!loggedIn.value) return
  projects.value = await api<Project[]>('/api/admin/projects')
}

async function saveProject() {
  const body = JSON.stringify(projectForm.value)
  const id = projectForm.value.id
  const url = id ? `/api/admin/projects/${id}` : '/api/admin/projects'
  const method = id ? 'PUT' : 'POST'
  await api<Project>(url, { method, body })
  projectForm.value = {}
  message.value = '项目已保存'
  await loadProjects()
  await loadSite()
}

async function editProject(project: Project) {
  projectForm.value = { ...project }
}

async function deleteProject(project: Project) {
  if (!project.id) return
  await api(`/api/admin/projects/${project.id}`, { method: 'DELETE' })
  message.value = '项目已删除'
  await loadProjects()
  await loadSite()
}

async function loadBlogs() {
  if (!loggedIn.value) return
  blogs.value = await api<Blog[]>('/api/admin/blogs')
}

async function saveBlog() {
  const body = JSON.stringify(blogForm.value)
  const id = blogForm.value.id
  const url = id ? `/api/admin/blogs/${id}` : '/api/admin/blogs'
  const method = id ? 'PUT' : 'POST'
  await api<Blog>(url, { method, body })
  blogForm.value = {}
  message.value = '文章已保存'
  await loadBlogs()
  await loadSite()
}

async function editBlog(blog: Blog) {
  blogForm.value = { ...blog }
}

async function deleteBlog(blog: Blog) {
  if (!blog.id) return
  await api(`/api/admin/blogs/${blog.id}`, { method: 'DELETE' })
  message.value = '文章已删除'
  await loadBlogs()
  await loadSite()
}

async function loadFiles() {
  if (!loggedIn.value) return
  files.value = await api<FileItem[]>('/api/admin/files')
}

async function uploadFile(event: Event) {
  const input = event.target as HTMLInputElement
  const file = input.files?.[0]
  if (!file) return
  const formData = new FormData()
  formData.append('file', file)
  const uploaded = await api<FileItem>('/api/admin/files', { method: 'POST', body: formData })
  message.value = `上传成功，文件 ID：${uploaded.id}`
  input.value = ''
  await loadFiles()
  await loadSite()
}

function switchView(next: ViewName) {
  view.value = next
  if (next === 'admin') {
    checkLogin().then(() => {
      if (loggedIn.value) loadAdminData()
    })
  }
}

onMounted(async () => {
  await loadSite()
  await checkLogin()
})
</script>

<template>
  <div class="app-shell">
    <header class="topbar">
      <button class="brand" type="button" @click="switchView('home')">Career CMS</button>
      <nav>
        <button :class="{ active: view === 'home' }" type="button" @click="switchView('home')">前台首页</button>
        <button :class="{ active: view === 'admin' }" type="button" @click="switchView('admin')">后台管理</button>
      </nav>
    </header>

    <main v-if="view === 'home'" class="page">
      <section class="hero">
        <p class="eyebrow">Java Backend Developer</p>
        <h1>{{ profile.fullName || '你的名字' }}</h1>
        <h2>{{ profile.title || 'Java 后端开发工程师' }}</h2>
        <p class="summary">{{ profile.summary || '正在从后端 CMS 加载个人简介。' }}</p>
        <div class="meta-line">
          <span v-if="profile.location">{{ profile.location }}</span>
          <span v-if="profile.email">{{ profile.email }}</span>
          <span v-if="profile.phone">{{ profile.phone }}</span>
        </div>
        <div class="actions">
          <a href="/resume">下载简历</a>
          <a v-if="profile.githubUrl" :href="profile.githubUrl" target="_blank" rel="noreferrer">GitHub</a>
          <a v-if="profile.email" :href="`mailto:${profile.email}`">联系我</a>
        </div>
      </section>

      <p v-if="loading" class="state">加载中...</p>
      <p v-else-if="error" class="state error">{{ error }}</p>

      <section v-if="!loading && !error" class="grid">
        <article>
          <h3>技能</h3>
          <ul>
            <li v-for="skill in site.skills" :key="skill.id || skill.name">
              {{ skill.name }} · {{ skill.category }} · {{ skill.levelText }}
            </li>
          </ul>
          <p v-if="!site.skills?.length" class="empty">还没有添加技能。</p>
        </article>

        <article>
          <h3>项目</h3>
          <ul>
            <li v-for="project in site.projects" :key="project.id || project.name">
              <strong>{{ project.name }}</strong>
              <span>{{ project.summary }}</span>
            </li>
          </ul>
          <p v-if="!site.projects?.length" class="empty">还没有添加项目。</p>
        </article>

        <article>
          <h3>文章</h3>
          <ul>
            <li v-for="blog in site.articles" :key="blog.id || blog.title">
              <a v-if="blog.url" :href="blog.url" target="_blank" rel="noreferrer">{{ blog.title }}</a>
              <span v-else>{{ blog.title }}</span>
            </li>
          </ul>
          <p v-if="!site.articles?.length" class="empty">还没有添加文章。</p>
        </article>

        <article>
          <h3>经历</h3>
          <ul>
            <li v-for="item in site.experiences" :key="item.id || item.title">
              <strong>{{ item.title }}</strong>
              <span>{{ item.organization }} · {{ item.periodText }}</span>
              <span>{{ item.description }}</span>
            </li>
          </ul>
          <p v-if="!site.experiences?.length" class="empty">还没有添加经历。</p>
        </article>

        <article>
          <h3>联系方式</h3>
          <ul>
            <li v-for="contact in site.contacts" :key="contact.id || contact.label">
              <a v-if="contact.url" :href="contact.url" target="_blank" rel="noreferrer">
                {{ contact.label }}：{{ contact.valueText }}
              </a>
              <span v-else>{{ contact.label }}：{{ contact.valueText }}</span>
            </li>
          </ul>
          <p v-if="!site.contacts?.length" class="empty">还没有添加联系方式。</p>
        </article>

        <article class="callout-card">
          <h3>当前状态</h3>
          <p>这个页面已经连接后端 CMS。进入后台后，你可以维护站点资料、项目、文章、文件、技能、经历和联系方式。</p>
          <button type="button" @click="switchView('admin')">进入后台</button>
        </article>
      </section>
    </main>

    <main v-else class="page admin-page">
      <section v-if="!loggedIn" class="panel login-panel">
        <p class="eyebrow">Admin</p>
        <h1>后台登录</h1>
        <form class="form" @submit.prevent="login">
          <label>用户名<input v-model="loginForm.username" autocomplete="username" /></label>
          <label>密码<input v-model="loginForm.password" type="password" autocomplete="current-password" /></label>
          <button class="primary" type="submit">登录</button>
        </form>
      </section>

      <template v-else>
        <section class="admin-head">
          <div>
            <p class="eyebrow">Dashboard</p>
            <h1>内容管理</h1>
          </div>
          <button type="button" @click="logout">退出登录</button>
        </section>

        <section class="tabs">
          <button :class="{ active: adminTab === 'profile' }" type="button" @click="adminTab = 'profile'">站点资料</button>
          <button :class="{ active: adminTab === 'projects' }" type="button" @click="adminTab = 'projects'">项目管理</button>
          <button :class="{ active: adminTab === 'blogs' }" type="button" @click="adminTab = 'blogs'">文章管理</button>
          <button :class="{ active: adminTab === 'files' }" type="button" @click="adminTab = 'files'">文件上传</button>
        </section>

        <p v-if="message" class="state success">{{ message }}</p>
        <p v-if="error" class="state error">{{ error }}</p>

        <section v-if="adminTab === 'profile'" class="panel">
          <h2>站点资料</h2>
          <div class="form-grid">
            <label>姓名<input v-model="site.profile!.fullName" /></label>
            <label>职位<input v-model="site.profile!.title" /></label>
            <label>城市<input v-model="site.profile!.location" /></label>
            <label>邮箱<input v-model="site.profile!.email" /></label>
            <label>GitHub<input v-model="site.profile!.githubUrl" /></label>
            <label>简历文件 ID<input v-model.number="site.profile!.resumeFileId" type="number" /></label>
          </div>
          <label>简介<textarea v-model="site.profile!.summary" rows="4"></textarea></label>

          <div class="manager-grid">
            <section class="sub-panel">
              <h3>技能</h3>
              <div class="inline-form">
                <input v-model="skillForm.name" placeholder="技能名" />
                <input v-model="skillForm.category" placeholder="分类" />
                <input v-model="skillForm.levelText" placeholder="熟练度" />
                <button type="button" @click="addSkill">添加</button>
              </div>
              <div v-for="(skill, index) in site.skills" :key="`${skill.name}-${index}`" class="mini-row">
                <span>{{ skill.name }} · {{ skill.category }} · {{ skill.levelText }}</span>
                <button type="button" @click="removeSkill(index)">删除</button>
              </div>
            </section>

            <section class="sub-panel">
              <h3>经历</h3>
              <div class="inline-form">
                <input v-model="experienceForm.title" placeholder="标题" />
                <input v-model="experienceForm.organization" placeholder="组织/公司" />
                <input v-model="experienceForm.periodText" placeholder="时间" />
                <textarea v-model="experienceForm.description" rows="2" placeholder="描述"></textarea>
                <button type="button" @click="addExperience">添加</button>
              </div>
              <div v-for="(item, index) in site.experiences" :key="`${item.title}-${index}`" class="mini-row">
                <span>{{ item.title }} · {{ item.organization }} · {{ item.periodText }}</span>
                <button type="button" @click="removeExperience(index)">删除</button>
              </div>
            </section>

            <section class="sub-panel">
              <h3>联系方式</h3>
              <div class="inline-form">
                <input v-model="contactForm.label" placeholder="名称，如 邮箱" />
                <input v-model="contactForm.valueText" placeholder="展示内容" />
                <input v-model="contactForm.url" placeholder="链接，可选" />
                <button type="button" @click="addContact">添加</button>
              </div>
              <div v-for="(contact, index) in site.contacts" :key="`${contact.label}-${index}`" class="mini-row">
                <span>{{ contact.label }}：{{ contact.valueText }}</span>
                <button type="button" @click="removeContact(index)">删除</button>
              </div>
            </section>
          </div>

          <button class="primary" type="button" @click="saveSite">保存站点资料</button>
        </section>

        <section v-if="adminTab === 'projects'" class="two-col">
          <form class="panel form" @submit.prevent="saveProject">
            <h2>{{ projectForm.id ? '编辑项目' : '新增项目' }}</h2>
            <label>项目名<input v-model="projectForm.name" required /></label>
            <label>角色<input v-model="projectForm.roleText" /></label>
            <label>技术栈<input v-model="projectForm.techStack" /></label>
            <label>仓库地址<input v-model="projectForm.repoUrl" /></label>
            <label>演示地址<input v-model="projectForm.demoUrl" /></label>
            <label>简介<textarea v-model="projectForm.summary" rows="4"></textarea></label>
            <button class="primary" type="submit">保存项目</button>
          </form>
          <section class="panel">
            <h2>项目列表</h2>
            <div v-for="project in projects" :key="project.id" class="row-card">
              <strong>{{ project.name }}</strong>
              <span>{{ project.summary }}</span>
              <div>
                <button type="button" @click="editProject(project)">编辑</button>
                <button type="button" @click="deleteProject(project)">删除</button>
              </div>
            </div>
          </section>
        </section>

        <section v-if="adminTab === 'blogs'" class="two-col">
          <form class="panel form" @submit.prevent="saveBlog">
            <h2>{{ blogForm.id ? '编辑文章' : '新增文章' }}</h2>
            <label>标题<input v-model="blogForm.title" required /></label>
            <label>链接<input v-model="blogForm.url" /></label>
            <label>发布日期<input v-model="blogForm.publishedAt" /></label>
            <label>摘要<textarea v-model="blogForm.summary" rows="4"></textarea></label>
            <button class="primary" type="submit">保存文章</button>
          </form>
          <section class="panel">
            <h2>文章列表</h2>
            <div v-for="blog in blogs" :key="blog.id" class="row-card">
              <strong>{{ blog.title }}</strong>
              <span>{{ blog.summary }}</span>
              <div>
                <button type="button" @click="editBlog(blog)">编辑</button>
                <button type="button" @click="deleteBlog(blog)">删除</button>
              </div>
            </div>
          </section>
        </section>

        <section v-if="adminTab === 'files'" class="panel">
          <h2>文件上传</h2>
          <input type="file" accept="image/*,application/pdf" @change="uploadFile" />
          <div class="file-grid">
            <article v-for="file in files" :key="file.id" class="file-card">
              <strong>#{{ file.id }} {{ file.originalName }}</strong>
              <span>{{ file.contentType }} · {{ Math.ceil((file.sizeBytes || 0) / 1024) }} KB</span>
              <a :href="file.relativePath" target="_blank" rel="noreferrer">打开文件</a>
            </article>
          </div>
        </section>
      </template>
    </main>
  </div>
</template>

<style scoped>
.app-shell {
  min-height: 100vh;
  color: #1d2430;
  background: #f6f8fb;
  font-family: Inter, 'PingFang SC', 'Microsoft YaHei', Arial, sans-serif;
}

.topbar {
  position: sticky;
  top: 0;
  z-index: 10;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px clamp(20px, 6vw, 88px);
  border-bottom: 1px solid #dce3ec;
  background: rgba(246, 248, 251, 0.94);
  backdrop-filter: blur(12px);
}

button,
.actions a {
  min-height: 40px;
  padding: 0 14px;
  border: 1px solid #dce3ec;
  border-radius: 6px;
  color: inherit;
  background: #fff;
  text-decoration: none;
  font: inherit;
  font-weight: 700;
  cursor: pointer;
}

.brand {
  border: 0;
  background: transparent;
  font-size: 18px;
}

nav,
.tabs,
.actions,
.admin-head {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  align-items: center;
}

nav .active,
.tabs .active,
.primary {
  border-color: #0b6f6a;
  background: #0b6f6a;
  color: #fff;
}

.page {
  padding: 56px clamp(20px, 6vw, 88px);
}

.hero {
  max-width: 820px;
  margin-bottom: 44px;
}

.eyebrow {
  margin: 0 0 12px;
  color: #bf6b35;
  font-size: 13px;
  font-weight: 800;
  text-transform: uppercase;
}

h1 {
  margin: 0;
  font-size: clamp(42px, 8vw, 84px);
  line-height: 1;
}

h2 {
  margin: 0 0 18px;
  color: #1d2430;
}

.hero h2 {
  margin-top: 18px;
  color: #0b6f6a;
}

.summary {
  max-width: 720px;
  color: #667085;
  font-size: 18px;
  line-height: 1.8;
}

.meta-line {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin: 18px 0 0;
  color: #667085;
  font-weight: 700;
}

.meta-line span {
  padding: 6px 10px;
  border: 1px solid #dce3ec;
  border-radius: 6px;
  background: #fff;
}

.grid,
.two-col,
.form-grid,
.file-grid,
.manager-grid {
  display: grid;
  gap: 16px;
}

.grid {
  grid-template-columns: repeat(3, minmax(0, 1fr));
}

.two-col {
  grid-template-columns: minmax(320px, 0.8fr) minmax(0, 1.2fr);
}

.form-grid {
  grid-template-columns: repeat(3, minmax(0, 1fr));
}

.file-grid {
  grid-template-columns: repeat(2, minmax(0, 1fr));
  margin-top: 16px;
}

.manager-grid {
  grid-template-columns: 1fr;
  margin: 18px 0;
}

article,
.panel,
.sub-panel {
  padding: 20px;
  border: 1px solid #dce3ec;
  border-radius: 8px;
  background: #fff;
}

ul {
  display: grid;
  gap: 12px;
  padding: 0;
  list-style: none;
}

li span,
.row-card span,
.file-card span,
.state,
.empty {
  display: block;
  color: #667085;
}

.callout-card {
  background: #eef8f7;
}

.callout-card p {
  color: #526070;
  line-height: 1.7;
}

.admin-head {
  justify-content: space-between;
  margin-bottom: 20px;
}

.tabs {
  margin-bottom: 18px;
}

.form,
label {
  display: grid;
  gap: 10px;
}

label {
  margin-bottom: 14px;
  color: #667085;
  font-weight: 700;
}

input,
textarea {
  width: 100%;
  border: 1px solid #dce3ec;
  border-radius: 6px;
  padding: 11px 12px;
  color: #1d2430;
  background: #fbfcfe;
  font: inherit;
  box-sizing: border-box;
}

.row-card,
.file-card,
.mini-row {
  display: grid;
  gap: 8px;
  margin-bottom: 12px;
  padding: 14px;
  border: 1px solid #dce3ec;
  border-radius: 8px;
  background: #fbfcfe;
}

.row-card div {
  display: flex;
  gap: 8px;
}

.inline-form {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr)) auto;
  gap: 10px;
  align-items: start;
  margin-bottom: 14px;
}

.inline-form textarea {
  grid-column: 1 / -2;
}

.mini-row {
  grid-template-columns: minmax(0, 1fr) auto;
  align-items: center;
}

.success {
  color: #067647;
}

.error {
  color: #b42318;
}

@media (max-width: 900px) {
  .grid,
  .two-col,
  .form-grid,
  .file-grid,
  .inline-form {
    grid-template-columns: 1fr;
  }

  .inline-form textarea {
    grid-column: auto;
  }

  .topbar,
  .admin-head {
    align-items: flex-start;
    flex-direction: column;
  }
}
</style>
