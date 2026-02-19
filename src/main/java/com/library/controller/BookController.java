package com.library.controller;

import com.library.service.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.library.dto.BookResponseDTO;
import com.library.dto.BookRequestDTO;

@RestController
@RequestMapping("/api/books")
@CrossOrigin("*")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public BookResponseDTO addBook(@RequestBody BookRequestDTO request) {
        return service.addBook(request);
    }

    @GetMapping
    public List<BookResponseDTO> getAllBooks() {
        return service.getAllBooks();
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        service.deleteBook(id);
    }
}

