CREATE TABLE IF NOT EXISTS movies (
    movie_id SERIAL PRIMARY KEY,
    title VARCHAR(30) NOT NULL UNIQUE,
    status VARCHAR(20) NOT NULL,
    release_date TIMESTAMP NOT NULL,
    version BIGINT
);