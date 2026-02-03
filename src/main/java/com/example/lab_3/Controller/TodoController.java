package com.example.lab_3.Controller;

import com.example.lab_3.DTO.Todo.TodoCreateDto;
import com.example.lab_3.DTO.Todo.TodoResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.Todo;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/todo")
public class TodoController {
    private final Map<Long, Todo> todos = new HashMap<>();
    private TodoResponseDto toDto(Todo todo) {
        TodoResponseDto dto = new TodoResponseDto();
        dto.setId(todo.getId());
        dto.setTitle(todo.getTitle());
        dto.setCompleted(todo.getCompleted());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<TodoResponseDto>> getTodoByCompletion(@RequestParam(value="done", required = false) Boolean completed) {
        return ResponseEntity.ok(todos.values().stream()
                .filter(t -> completed == null || Objects.equals(t.getCompleted(),completed))
                .map(this::toDto)
                .toList());
    }
    @PostMapping
    public ResponseEntity<TodoResponseDto> addTodo(@Valid @RequestBody TodoCreateDto dto) {
        Todo todo = new Todo();
        todo.setId(IdGenerator.nextId());
        todo.setTitle(dto.getTitle());
        todo.setCompleted(dto.getCompleted());
        todos.put(todo.getId(), todo);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(todo));
    }
    @DeleteMapping
    public ResponseEntity<TodoResponseDto> deleteTodoById(@RequestParam long id) {
        Todo todo = todos.get(id);
        if (todo == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        todos.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(todo));
    }
    @PutMapping
    public ResponseEntity<TodoResponseDto> updateTodo(@RequestParam long id, @Valid @RequestBody TodoCreateDto dto){
        Todo todo = todos.get(id);
        if (todo == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        todo.setTitle(dto.getTitle());
        todo.setCompleted(dto.getCompleted());
        return ResponseEntity.ok(toDto(todo));
    }
}
