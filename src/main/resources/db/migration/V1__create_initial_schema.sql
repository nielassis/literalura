-- Criar tabela de autores
CREATE TABLE IF NOT EXISTS authors (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    birth_year VARCHAR(255),
    death_year VARCHAR(255)
);

-- Criar tabela de idiomas
CREATE TABLE IF NOT EXISTS languages (
    id BIGSERIAL PRIMARY KEY,
    abbreviation VARCHAR(10) NOT NULL UNIQUE
);

-- Criar tabela de livros
CREATE TABLE IF NOT EXISTS books (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL UNIQUE,
    download INTEGER,
    author_id BIGINT,
    FOREIGN KEY (author_id) REFERENCES authors(id)
);

-- Criar tabela de relacionamento entre livros e idiomas
CREATE TABLE IF NOT EXISTS book_languages (
    book_id BIGINT NOT NULL,
    language_id BIGINT NOT NULL,
    PRIMARY KEY (book_id, language_id),
    FOREIGN KEY (book_id) REFERENCES books(id),
    FOREIGN KEY (language_id) REFERENCES languages(id)
); 