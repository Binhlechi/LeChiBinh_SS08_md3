package org.example.ss08.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ss08.dto.request.BookCreateDTO;
import org.example.ss08.dto.request.BookUpdateStockDTO;
import org.example.ss08.dto.response.BookResponseDTO;
import org.example.ss08.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // CREATE
    @PostMapping
    public ResponseEntity<BookResponseDTO> createBook(
            @Valid @ModelAttribute BookCreateDTO dto
    ) throws IOException {

        return ResponseEntity.ok(bookService.createBook(dto));
    }

    // UPDATE STOCK
    @PatchMapping("/update/{id}")
    public ResponseEntity<BookResponseDTO> updateBookStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto
    ) {
        return ResponseEntity.ok(bookService.updateBook(id, dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDTO> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }
}