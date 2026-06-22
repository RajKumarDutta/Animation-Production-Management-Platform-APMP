CREATE TABLE IF NOT EXISTS shots (
    shot_id SERIAL PRIMARY KEY,
    sequence_id INT,
    shot_code VARCHAR(20) NOT NULL,
    status VARCHAR(30) NOT NULL,
    version BIGINT,
    FOREIGN KEY (sequence_id) REFERENCES sequences(sequence_id) ON DELETE CASCADE
);