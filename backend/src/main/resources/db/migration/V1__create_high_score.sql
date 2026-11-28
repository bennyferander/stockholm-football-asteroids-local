CREATE TABLE high_score (id BIGSERIAL PRIMARY KEY, player_name VARCHAR(16) NOT NULL CHECK (length(trim(player_name)) > 0), points INTEGER NOT NULL CHECK (points >= 0), created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP);
CREATE INDEX idx_score_points ON high_score(points DESC, created_at ASC);
