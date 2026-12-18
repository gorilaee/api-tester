-- V3__create_execution_history.sql
-- Create api_execution_history table for Milestone 4

CREATE TABLE IF NOT EXISTS api_execution_history (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    profile_id BIGINT REFERENCES api_profiles(id) ON DELETE SET NULL,
    profile_name VARCHAR(100),
    url TEXT NOT NULL,
    http_method VARCHAR(10) NOT NULL,
    status_code INT NOT NULL,
    status_text VARCHAR(50),
    duration_ms BIGINT NOT NULL,
    request_body TEXT,
    response_body TEXT,
    executed_at TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_api_execution_history_user_id ON api_execution_history(user_id);
CREATE INDEX IF NOT EXISTS idx_api_execution_history_executed_at ON api_execution_history(executed_at DESC);
