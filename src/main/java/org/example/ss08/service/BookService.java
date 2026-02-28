package org.example.ss08.service;

import lombok.RequiredArgsConstructor;
import org.example.ss08.dto.request.BookCreateDTO;
import org.example.ss08.dto.request.BookUpdateStockDTO;
import org.example.ss08.dto.response.BookResponseDTO;
import org.example.ss08.entity.Book;
import org.example.ss08.exception.ResourceNotFoundException;
import org.example.ss08.repository.BookRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    @Value("${upload.path}")
    private String uploadPath;

    // ================= CREATE =================

    public BookResponseDTO createBook(BookCreateDTO dto) throws IOException {

        MultipartFile file = dto.getCoverImage();
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        File folder = new File(uploadPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File destination = new File(uploadPath + File.separator + fileName);
        file.transferTo(destination);

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(fileName);

        Book savedBook = bookRepository.save(book);

        return mapToResponse(savedBook);
    }

    // ================= UPDATE STOCK =================

    public BookResponseDTO updateBook(Long id, BookUpdateStockDTO dto) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id: " + id)
                );

        book.setStock(dto.getStock());

        Book updatedBook = bookRepository.save(book);

        return mapToResponse(updatedBook);
    }

    // ================= MAP FUNCTION =================

    private BookResponseDTO mapToResponse(Book book) {
        return new BookResponseDTO(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getStock(),
                book.getCoverUrl()
        );
    }
    public BookResponseDTO getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found with id: " + id)
                );

        return mapToResponse(book);
    }
}