package com.library.controller;

import com.library.entity.BookCopy;
import com.library.entity.CopyStatus;
import com.library.service.BookCopyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book-copies")
@CrossOrigin(origins = "http://localhost:4200")
public class BookCopyController {
    private final BookCopyService service;

    public BookCopyController(BookCopyService service) {
        this.service = service;
    }

    @GetMapping
    public List<BookCopy> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public BookCopy getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/book/{bookId}")
    public List<BookCopy> getByBook(@PathVariable Long bookId) {
        return service.getByBook(bookId);
    }

    @GetMapping("/status/{status}")
    public List<BookCopy> getByStatus(@PathVariable CopyStatus status) {
        return service.getByStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookCopy create(@Valid @RequestBody BookCopy copy) {
        return service.create(copy);
    }

    @PutMapping("/{id}")
    public BookCopy update(@PathVariable Long id, @Valid @RequestBody BookCopy copy) {
        return service.update(id, copy);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
