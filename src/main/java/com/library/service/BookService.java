
package com.library.service;

import com.library.dto.BookRequestDTO;
import com.library.dto.BookResponseDTO;
import java.util.List;

public interface BookService {
    BookResponseDTO addBook(BookRequestDTO request);
    List<BookResponseDTO> getAllBooks();
    void deleteBook(Long id);
}