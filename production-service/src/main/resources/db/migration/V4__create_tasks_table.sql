CREATE TABLE IF NOT EXISTS tasks (
    task_id SERIAL PRIMARY KEY,
    shot_id INT,
    artist_id VARCHAR(20) NOT NULL,
    task_type VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL,
    due_date TIMESTAMP NOT NULL,
    version BIGINT,
    FOREIGN KEY (shot_id) REFERENCES shots(shot_id) ON DELETE CASCADE
    );