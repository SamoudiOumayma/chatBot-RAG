-- =============================================
-- V2 : audit_logs, document_chunks, chat_suggestions
-- =============================================

-- =============================================
-- TABLE: audit_logs
-- Trace chaque interaction utilisateur avec le chatbot.
-- sources stocké en JSONB pour une recherche flexible.
-- =============================================
CREATE TABLE IF NOT EXISTS audit_logs (
    id               UUID        NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    user_id          VARCHAR     NOT NULL,
    tenant_id        VARCHAR     NOT NULL,
    question         TEXT        NOT NULL,
    sources          JSONB,
    provider         VARCHAR(20),
    response_time_ms BIGINT,
    timestamp        TIMESTAMP   NOT NULL DEFAULT NOW(),
    created_at       TIMESTAMP,
    updated_at       TIMESTAMP,
    created_by       VARCHAR,
    deleted          BOOLEAN     NOT NULL DEFAULT FALSE,
    version          INTEGER     NOT NULL DEFAULT 1
);

CREATE INDEX IF NOT EXISTS idx_audit_logs_user_id   ON audit_logs(user_id);
CREATE INDEX IF NOT EXISTS idx_audit_logs_tenant_id ON audit_logs(tenant_id);
CREATE INDEX IF NOT EXISTS idx_audit_logs_timestamp ON audit_logs(timestamp DESC);
CREATE INDEX IF NOT EXISTS idx_audit_logs_provider  ON audit_logs(provider);
CREATE INDEX IF NOT EXISTS idx_audit_logs_deleted   ON audit_logs(deleted);

-- =============================================
-- TABLE: document_chunks
-- Fragments de documents indexés dans le vector store.
-- Le champ embedding (vector 768) est géré par Spring AI / pgvector.
-- =============================================
CREATE TABLE IF NOT EXISTS document_chunks (
    id          UUID        NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    content     TEXT        NOT NULL,
    source      VARCHAR(500) NOT NULL,
    source_type VARCHAR(50) NOT NULL,
    tenant_id   VARCHAR,
    embedding   vector(768),
    created_at  TIMESTAMP,
    updated_at  TIMESTAMP,
    created_by  VARCHAR,
    deleted     BOOLEAN     NOT NULL DEFAULT FALSE,
    version     INTEGER     NOT NULL DEFAULT 1
);

-- Index HNSW pour la recherche par similarité cosinus (pgvector)
-- Nécessite que l'extension vector soit activée (déjà fait en V1)
CREATE INDEX IF NOT EXISTS idx_document_chunks_embedding
    ON document_chunks USING hnsw (embedding vector_cosine_ops);

CREATE INDEX IF NOT EXISTS idx_document_chunks_tenant_id   ON document_chunks(tenant_id);
CREATE INDEX IF NOT EXISTS idx_document_chunks_source_type ON document_chunks(source_type);
CREATE INDEX IF NOT EXISTS idx_document_chunks_source      ON document_chunks(source);
CREATE INDEX IF NOT EXISTS idx_document_chunks_deleted     ON document_chunks(deleted);

-- =============================================
-- TABLE: chat_suggestions
-- Questions suggérées affichées dans l'interface du chatbot.
-- tenant_id NULL = suggestion commune à tous les tenants.
-- =============================================
CREATE TABLE IF NOT EXISTS chat_suggestions (
    id            UUID        NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    question      TEXT        NOT NULL,
    category      VARCHAR(100),
    tenant_id     VARCHAR,
    display_order INTEGER     NOT NULL DEFAULT 0,
    active        BOOLEAN     NOT NULL DEFAULT TRUE,
    created_at    TIMESTAMP,
    updated_at    TIMESTAMP,
    created_by    VARCHAR,
    deleted       BOOLEAN     NOT NULL DEFAULT FALSE,
    version       INTEGER     NOT NULL DEFAULT 1
);

CREATE INDEX IF NOT EXISTS idx_chat_suggestions_tenant_active ON chat_suggestions(tenant_id, active);
CREATE INDEX IF NOT EXISTS idx_chat_suggestions_category      ON chat_suggestions(category);
CREATE INDEX IF NOT EXISTS idx_chat_suggestions_deleted       ON chat_suggestions(deleted);
