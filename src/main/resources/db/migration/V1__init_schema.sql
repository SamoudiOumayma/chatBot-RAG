-- Enable pgvector extension for Spring AI vector store
CREATE EXTENSION IF NOT EXISTS vector;

-- =============================================
-- TABLE: conversations
-- =============================================
CREATE TABLE IF NOT EXISTS conversations (
    id              UUID        NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    user_id         VARCHAR     NOT NULL,
    tenant_id       VARCHAR     NOT NULL,
    title           VARCHAR,
    created_at      TIMESTAMP,
    updated_at      TIMESTAMP,
    created_by      VARCHAR,
    deleted         BOOLEAN     NOT NULL DEFAULT FALSE,
    version         INTEGER     NOT NULL DEFAULT 1
);

-- =============================================
-- TABLE: chat_messages
-- =============================================
CREATE TABLE IF NOT EXISTS chat_messages (
    id              UUID        NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    conversation_id UUID        NOT NULL REFERENCES conversations(id),
    role            VARCHAR     NOT NULL,
    content         TEXT        NOT NULL,
    tokens_used     INTEGER,
    created_at      TIMESTAMP,
    updated_at      TIMESTAMP,
    created_by      VARCHAR,
    deleted         BOOLEAN     NOT NULL DEFAULT FALSE,
    version         INTEGER     NOT NULL DEFAULT 1
);

-- =============================================
-- TABLE: indexation_jobs
-- =============================================
CREATE TABLE IF NOT EXISTS indexation_jobs (
    id              UUID        NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    source_type     VARCHAR     NOT NULL,
    status          VARCHAR     NOT NULL,
    started_at      TIMESTAMP,
    finished_at     TIMESTAMP,
    chunks_count    INTEGER     DEFAULT 0,
    error_message   TEXT,
    tenant_id       VARCHAR,
    created_at      TIMESTAMP,
    updated_at      TIMESTAMP,
    created_by      VARCHAR,
    deleted         BOOLEAN     NOT NULL DEFAULT FALSE,
    version         INTEGER     NOT NULL DEFAULT 1
);

-- =============================================
-- INDEXES
-- =============================================
CREATE INDEX IF NOT EXISTS idx_conversations_user_id      ON conversations(user_id);
CREATE INDEX IF NOT EXISTS idx_conversations_tenant_id    ON conversations(tenant_id);
CREATE INDEX IF NOT EXISTS idx_conversations_deleted      ON conversations(deleted);
CREATE INDEX IF NOT EXISTS idx_chat_messages_conversation ON chat_messages(conversation_id);
CREATE INDEX IF NOT EXISTS idx_chat_messages_deleted      ON chat_messages(deleted);
CREATE INDEX IF NOT EXISTS idx_indexation_jobs_tenant     ON indexation_jobs(tenant_id);
CREATE INDEX IF NOT EXISTS idx_indexation_jobs_status     ON indexation_jobs(status);
CREATE INDEX IF NOT EXISTS idx_indexation_jobs_source     ON indexation_jobs(source_type);
