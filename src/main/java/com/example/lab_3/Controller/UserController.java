package com.example.lab_3.Controller;

import com.example.lab_3.DTO.User.UserCreateDto;
import com.example.lab_3.DTO.User.UserResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private final Map<Long, User> users = new HashMap<>();
    private UserResponseDto toDto(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
    @PostMapping
    public ResponseEntity<UserResponseDto> addUser(@Valid @RequestBody UserCreateDto dto) {
        User user = new User();
        user.setId(IdGenerator.nextId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        users.put(user.getId(), user);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(user));
    }
    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getUserById(@RequestParam(required = false) Long id) {
        if (id != null) {
            User user = users.get(id);
            if (user == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            } else {
                return ResponseEntity.ok(List.of(toDto(user)));
            }
        }
        return ResponseEntity.ok(users.values().stream().map(this::toDto).toList());
    }
    @DeleteMapping
    public ResponseEntity<UserResponseDto> deleteUserById(@RequestParam long id) {
        User user = users.get(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        users.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(user));
    }
    @PutMapping
    public ResponseEntity<UserResponseDto> updateUser(@RequestParam long id, @Valid @RequestBody UserCreateDto dto){
        User user = users.get(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        return ResponseEntity.ok(toDto(user));
    }
}
