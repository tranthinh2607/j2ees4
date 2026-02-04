package com.example.TranThinh.controllers;

import com.example.TranThinh.services.BookService;
import com.example.TranThinh.services.CategoryService;
import com.example.TranThinh.viewmodels.BookGetVm;
import com.example.TranThinh.viewmodels.BookPostVm; // Import thêm cái này
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "*") // Cho phép gọi từ bất kỳ nguồn nào
@RequiredArgsConstructor
public class ApiController {
    private final BookService bookService;
    private final CategoryService categoryService;

    // --- LẤY DANH SÁCH SÁCH ---
    @GetMapping("/books")
    public ResponseEntity<List<BookGetVm>> getAllBooks(Integer pageNo, Integer pageSize, String sortBy) {
        return ResponseEntity.ok(bookService.getAllBooks(
                pageNo == null ? 0 : pageNo,
                pageSize == null ? 20 : pageSize,
                sortBy == null ? "id" : sortBy)
                .stream()
                .map(BookGetVm::from)
                .toList());
    }

    // --- LẤY SÁCH THEO ID ---
    @GetMapping("/books/id/{id}")
    public ResponseEntity<BookGetVm> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id)
                .map(BookGetVm::from)
                .orElse(null));
    }

    // --- XÓA SÁCH ---
    @DeleteMapping("/books/{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Long id) {
        bookService.deleteBookById(id);
        return ResponseEntity.ok().build();
    }

    // --- TÌM KIẾM SÁCH ---
    @GetMapping("/books/search")
    public ResponseEntity<List<BookGetVm>> searchBooks(String keyword) {
        return ResponseEntity.ok(bookService.searchBook(keyword)
                .stream()
                .map(BookGetVm::from)
                .toList());
    }

    // --- THÊM SÁCH MỚI
    @PostMapping("/books")
    public ResponseEntity<Void> addBook(@RequestBody BookPostVm bookPostVm) {
        bookService.addBookFromVm(bookPostVm); 
        return ResponseEntity.ok().build();
    }

    // --- CẬP NHẬT SÁCH
    @PutMapping("/books/{id}")
    public ResponseEntity<Void> updateBook(@PathVariable Long id, @RequestBody BookPostVm bookPostVm) {
        bookService.updateBookFromVm(id, bookPostVm);
        return ResponseEntity.ok().build();
    }
    
}