package com.example.lab_3.Controller;

import com.example.lab_3.DTO.Book.BookCreateDto;
import com.example.lab_3.DTO.Book.BookResponseDto;
import com.example.lab_3.Model.Book;
import com.example.lab_3.Model.IdGenerator;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/book")
public class BookController {
    private final Map<Long, Book> books = new HashMap<>();
    private BookResponseDto toDto(Book book) {
        BookResponseDto dto = new BookResponseDto();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setYear(book.getYear());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getBookByAuthorName(@RequestParam(value="author", required = false) String authorName) {
        if (authorName == null) {
            return ResponseEntity.ok(books.values().stream().map(this::toDto).toList());
        }else{
            List <BookResponseDto> author_dtos = new ArrayList<>();
            for (Book book : books.values()){
                if (book.getAuthor().toLowerCase().contains(authorName.toLowerCase())){
                    author_dtos.add(toDto(book));
                }
            }
            if (author_dtos.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            return ResponseEntity.ok(author_dtos);
        }
    }
    @PostMapping
    public ResponseEntity<BookResponseDto> addBook(@Valid @RequestBody BookCreateDto dto) {
        Book book = new Book();
        book.setId(IdGenerator.nextId());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setYear(dto.getYear());
        books.put(book.getId(), book);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(book));
    }
    @DeleteMapping
    public ResponseEntity<BookResponseDto> deleteBookById(@RequestParam long id) {
        Book book = books.get(id);
        if (book == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        books.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(book));
    }
    @PutMapping
    public ResponseEntity<BookResponseDto> updateBook(@RequestParam long id, @Valid @RequestBody BookCreateDto dto){
        Book book = books.get(id);
        if (book == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setYear(dto.getYear());
        return ResponseEntity.ok(toDto(book));
    }
}
