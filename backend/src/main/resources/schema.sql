CREATE TABLE IF NOT EXISTS cms_user (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'ADMIN',
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_by VARCHAR(50) NOT NULL DEFAULT 'system',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(50) NOT NULL DEFAULT 'system',
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    del_flag BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS cms_folder (
    id BIGSERIAL PRIMARY KEY,
    folder_code VARCHAR(64) NOT NULL UNIQUE,
    parent_folder_code VARCHAR(64) NOT NULL DEFAULT '-1',
    title VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    sort INT NOT NULL DEFAULT 0,
    created_by VARCHAR(50) NOT NULL DEFAULT 'system',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(50) NOT NULL DEFAULT 'system',
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    del_flag BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS cms_article (
    id BIGSERIAL PRIMARY KEY,
    article_code VARCHAR(64) NOT NULL UNIQUE,
    folder_code VARCHAR(64) NOT NULL,
    title VARCHAR(200) NOT NULL,
    content_md TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    published_at TIMESTAMP NULL,
    sort INT NOT NULL DEFAULT 0,
    created_by VARCHAR(50) NOT NULL DEFAULT 'system',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_by VARCHAR(50) NOT NULL DEFAULT 'system',
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    del_flag BOOLEAN NOT NULL DEFAULT FALSE,
    CONSTRAINT fk_cms_article_folder_code
        FOREIGN KEY (folder_code) REFERENCES cms_folder(folder_code)
);

CREATE TABLE IF NOT EXISTS cms_attachment (
    id BIGSERIAL PRIMARY KEY,
    attachment_code VARCHAR(64) NOT NULL UNIQUE,
    original_name VARCHAR(255) NOT NULL,
    stored_name VARCHAR(255) NOT NULL,
    file_url VARCHAR(500) NOT NULL,
    download_url VARCHAR(500),
    mime_type VARCHAR(100),
    file_size BIGINT NOT NULL DEFAULT 0,
    storage_type VARCHAR(50) NOT NULL DEFAULT 'LOCAL',
    created_by VARCHAR(50) NOT NULL DEFAULT 'system',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    del_flag BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS cms_attachment_ref (
    id BIGSERIAL PRIMARY KEY,
    attachment_code VARCHAR(64) NOT NULL,
    ref_type VARCHAR(50) NOT NULL,
    ref_code VARCHAR(64) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_cms_folder_parent_code ON cms_folder(parent_folder_code);
CREATE INDEX IF NOT EXISTS idx_cms_article_folder_code ON cms_article(folder_code);
CREATE INDEX IF NOT EXISTS idx_cms_article_status ON cms_article(status);
CREATE INDEX IF NOT EXISTS idx_cms_attachment_ref_ref_code ON cms_attachment_ref(ref_code);
