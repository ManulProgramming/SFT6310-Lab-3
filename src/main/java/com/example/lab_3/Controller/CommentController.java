package com.example.lab_3.Controller;

import com.example.lab_3.DTO.Comment.CommentCreateDto;
import com.example.lab_3.DTO.Comment.CommentResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.Comment;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/comment")
public class CommentController {
    private final Map<Long, Comment> comments = new HashMap<>();
    private CommentResponseDto toDto(Comment comment) {
        CommentResponseDto dto = new CommentResponseDto();
        dto.setId(comment.getId());
        dto.setAuthor(comment.getAuthor());
        dto.setText(comment.getText());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<CommentResponseDto>> getCommentByStatus(@RequestParam(value="text", required = false) String text) {
        return ResponseEntity.ok(comments.values().stream()
                .filter(t -> text == null || t.getText().toLowerCase().contains(text.toLowerCase()))
                .map(this::toDto)
                .toList());
    }
    @PostMapping
    public ResponseEntity<CommentResponseDto> addComment(@Valid @RequestBody CommentCreateDto dto) {
        Comment comment = new Comment();
        comment.setId(IdGenerator.nextId());
        comment.setText(dto.getText());
        comment.setAuthor(dto.getAuthor());
        comments.put(comment.getId(), comment);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(comment));
    }
    @DeleteMapping
    public ResponseEntity<CommentResponseDto> deleteCommentById(@RequestParam long id) {
        Comment comment = comments.get(id);
        if (comment == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        comments.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(comment));
    }
    @PutMapping
    public ResponseEntity<CommentResponseDto> updateComment(@RequestParam long id, @RequestBody Map<String, Object> dto){
        Comment comment = comments.get(id);
        if (comment == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        comment.setText(dto.get("text").toString());
        return ResponseEntity.ok(toDto(comment));
    }
}
