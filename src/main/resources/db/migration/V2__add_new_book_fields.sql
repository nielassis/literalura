-- Adicionar novos campos à tabela books
ALTER TABLE books ADD COLUMN IF NOT EXISTS publication_year INTEGER;
ALTER TABLE books ADD COLUMN IF NOT EXISTS page_count INTEGER;
ALTER TABLE books ADD COLUMN IF NOT EXISTS reading_difficulty INTEGER;
ALTER TABLE books ADD COLUMN IF NOT EXISTS added_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

-- Criar tabelas para as coleções
CREATE TABLE IF NOT EXISTS book_genres (
    book_id BIGINT NOT NULL,
    genre VARCHAR(255) NOT NULL,
    PRIMARY KEY (book_id, genre),
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS book_formats (
    book_id BIGINT NOT NULL,
    format VARCHAR(255) NOT NULL,
    PRIMARY KEY (book_id, format),
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS book_topics (
    book_id BIGINT NOT NULL,
    topic VARCHAR(255) NOT NULL,
    PRIMARY KEY (book_id, topic),
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
); 