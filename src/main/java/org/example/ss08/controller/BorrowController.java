package org.example.ss08.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ss08.dto.request.BorrowCreateDTO;
import org.example.ss08.entity.Borrow;
import org.example.ss08.repository.BorrowRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowRepository borrowRepository;

    @PostMapping
    public ResponseEntity<Borrow> createBorrow(
            @Valid @RequestBody BorrowCreateDTO dto
    ) {

        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        Borrow saved = borrowRepository.save(borrow);

        return ResponseEntity.ok(saved);
    }
}
