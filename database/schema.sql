CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

CREATE TABLE IF NOT EXISTS books (
    book_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    isbn VARCHAR(20) NOT NULL UNIQUE,
    title VARCHAR(200) NOT NULL,
    author_name VARCHAR(150) NOT NULL,
    publisher VARCHAR(150),
    category VARCHAR(80),
    publication_year INT,
    CONSTRAINT chk_publication_year CHECK (publication_year IS NULL OR publication_year BETWEEN 1000 AND 9999)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS book_copies (
    copy_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    book_id BIGINT NOT NULL,
    accession_number VARCHAR(40) NOT NULL UNIQUE,
    shelf_location VARCHAR(100),
    copy_status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',
    condition_notes VARCHAR(500),
    CONSTRAINT fk_book_copies_book FOREIGN KEY (book_id)
        REFERENCES books(book_id) ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT chk_copy_status CHECK (copy_status IN ('AVAILABLE', 'ISSUED', 'MAINTENANCE'))
) ENGINE=InnoDB;
