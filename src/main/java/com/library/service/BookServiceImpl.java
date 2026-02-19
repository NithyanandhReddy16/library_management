package com.library.service;

import com.library.dto.BookRequestDTO;
import com.library.dto.BookResponseDTO;
import org.springframework.stereotype.Service;   // ✅ IMPORTANT
import java.util.List;
import java.util.ArrayList;

@Service
public class BookServiceImpl implements BookService {

    public BookResponseDTO addBook(BookRequestDTO request) {
        return new BookResponseDTO();
    }

    public List<BookResponseDTO> getAllBooks() {
        return new ArrayList<>();
    }

    public void deleteBook(Long id) {

    }
}
