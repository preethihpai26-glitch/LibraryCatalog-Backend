package com.library.service;

import com.library.entity.Book;
import com.library.exception.ResourceNotFoundException;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Book> getAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Book getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    public Book create(Book book) {
        book.setBookId(null);
        if (repository.existsByIsbn(book.getIsbn())) {
            throw new IllegalArgumentException("A book with this ISBN already exists.");
        }
        return repository.save(book);
    }

    public Book update(Long id, Book updated) {
        Book existing = getById(id);
        repository.findByIsbn(updated.getIsbn()).ifPresent(found -> {
            if (!found.getBookId().equals(id)) {
                throw new IllegalArgumentException("Another book already uses this ISBN.");
            }
        });
        existing.setIsbn(updated.getIsbn());
        existing.setTitle(updated.getTitle());
        existing.setAuthorName(updated.getAuthorName());
        existing.setPublisher(updated.getPublisher());
        existing.setCategory(updated.getCategory());
        existing.setPublicationYear(updated.getPublicationYear());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Book existing = getById(id);
        repository.delete(existing);
    }
}
