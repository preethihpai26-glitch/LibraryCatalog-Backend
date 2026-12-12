package com.library.service;

import com.library.entity.Book;
import com.library.entity.BookCopy;
import com.library.entity.CopyStatus;
import com.library.exception.ResourceNotFoundException;
import com.library.repository.BookCopyRepository;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookCopyService {
    private final BookCopyRepository copyRepository;
    private final BookRepository bookRepository;

    public BookCopyService(BookCopyRepository copyRepository, BookRepository bookRepository) {
        this.copyRepository = copyRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional(readOnly = true)
    public List<BookCopy> getAll() {
        return copyRepository.findAll();
    }

    @Transactional(readOnly = true)
    public BookCopy getById(Long id) {
        return copyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book copy not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<BookCopy> getByBook(Long bookId) {
        if (!bookRepository.existsById(bookId)) {
            throw new ResourceNotFoundException("Book not found with id: " + bookId);
        }
        return copyRepository.findByBookBookId(bookId);
    }

    @Transactional(readOnly = true)
    public List<BookCopy> getByStatus(CopyStatus status) {
        return copyRepository.findByCopyStatus(status);
    }

    public BookCopy create(BookCopy copy) {
        copy.setCopyId(null);
        Long bookId = copy.getBook().getBookId();
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));
        copy.setBook(book);
        if (copyRepository.existsByAccessionNumber(copy.getAccessionNumber())) {
            throw new IllegalArgumentException("This accession number already exists.");
        }
        if (copy.getCopyStatus() == null) {
            copy.setCopyStatus(CopyStatus.AVAILABLE);
        }
        return copyRepository.save(copy);
    }

    public BookCopy update(Long id, BookCopy updated) {
        BookCopy existing = getById(id);
        Long bookId = updated.getBook().getBookId();
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));

        copyRepository.findAll().stream()
                .filter(c -> c.getAccessionNumber().equals(updated.getAccessionNumber())
                        && !c.getCopyId().equals(id))
                .findFirst()
                .ifPresent(c -> { throw new IllegalArgumentException("Another copy already uses this accession number."); });

        existing.setBook(book);
        existing.setAccessionNumber(updated.getAccessionNumber());
        existing.setShelfLocation(updated.getShelfLocation());
        existing.setCopyStatus(updated.getCopyStatus());
        existing.setConditionNotes(updated.getConditionNotes());
        return copyRepository.save(existing);
    }

    public void delete(Long id) {
        BookCopy existing = getById(id);
        if (existing.getCopyStatus() == CopyStatus.ISSUED) {
            throw new IllegalArgumentException("An issued copy cannot be deleted. Return it first.");
        }
        copyRepository.delete(existing);
    }
}
