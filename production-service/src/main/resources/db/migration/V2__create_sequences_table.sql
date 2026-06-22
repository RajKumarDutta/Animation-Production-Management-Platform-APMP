CREATE TABLE IF NOT EXISTS sequences (
    sequence_id SERIAL PRIMARY KEY,
    movie_id INT,
    name VARCHAR(30) NOT NULL UNIQUE,
    status VARCHAR(30) NOT NULL,
    version BIGINT,
    FOREIGN KEY (movie_id) REFERENCES movies(movie_id) ON DELETE CASCADE
);