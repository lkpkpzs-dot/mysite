CREATE TABLE IF NOT EXISTS admins (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(80) NOT NULL UNIQUE,
    password_hash VARCHAR(80) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS files (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    original_name VARCHAR(255) NOT NULL,
    stored_name VARCHAR(255) NOT NULL,
    relative_path VARCHAR(500) NOT NULL,
    content_type VARCHAR(120) NOT NULL,
    size_bytes BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS profile (
    id BIGINT PRIMARY KEY,
    full_name VARCHAR(120),
    title VARCHAR(160),
    location VARCHAR(120),
    summary TEXT,
    email VARCHAR(160),
    phone VARCHAR(80),
    github_url VARCHAR(255),
    linkedin_url VARCHAR(255),
    avatar_file_id BIGINT,
    resume_file_id BIGINT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS skills (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    category VARCHAR(120),
    level_text VARCHAR(80),
    sort_order INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS projects (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(160) NOT NULL,
    role_text VARCHAR(160),
    summary TEXT,
    tech_stack VARCHAR(255),
    repo_url VARCHAR(255),
    demo_url VARCHAR(255),
    image_file_id BIGINT,
    featured BOOLEAN DEFAULT FALSE,
    sort_order INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS experiences (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(160) NOT NULL,
    organization VARCHAR(160),
    period_text VARCHAR(120),
    description TEXT,
    sort_order INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS articles (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(180) NOT NULL,
    summary TEXT,
    url VARCHAR(255),
    published_at VARCHAR(80),
    featured BOOLEAN DEFAULT FALSE,
    sort_order INT DEFAULT 0
);

CREATE TABLE IF NOT EXISTS contacts (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    label VARCHAR(80) NOT NULL,
    value_text VARCHAR(180) NOT NULL,
    url VARCHAR(255),
    sort_order INT DEFAULT 0
);

INSERT INTO admins(username, password_hash)
VALUES ('admin', '9a4aabf0e5cf71cae2cea646613ce7e2a5919fa758e56819704be25a3a2c1f0b')
ON DUPLICATE KEY UPDATE username = username;

INSERT INTO profile(id, full_name, title, location, summary, email, github_url)
VALUES (1, '你的名字', 'Java 后端开发工程师', '中国', '专注 Spring Boot、MySQL、Linux 部署与业务系统开发。这里可以逐步补充你的求职亮点、项目经历和技术偏好。', 'your-email@example.com', 'https://github.com/')
ON DUPLICATE KEY UPDATE id = id;
