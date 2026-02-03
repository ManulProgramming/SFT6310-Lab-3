package com.example.lab_3.Controller;

import com.example.lab_3.DTO.Student.StudentCreateDto;
import com.example.lab_3.DTO.Student.StudentResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.Student;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final Map<Long, Student> students = new HashMap<>();
    private StudentResponseDto toDto(Student student) {
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setFullName(student.getFullName());
        dto.setCourse(student.getCourse());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getStudentByCourse(@RequestParam(value="course", required = false) Integer course) {
        if (course == null) {
            return ResponseEntity.ok(students.values().stream().map(this::toDto).toList());
        }else{
            List <StudentResponseDto> course_dtos = new ArrayList<>();
            for (Student student : students.values()){
                if (Objects.equals(student.getCourse(), course)){
                    course_dtos.add(toDto(student));
                }
            }
            if (course_dtos.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
            return ResponseEntity.ok(course_dtos);
        }
    }
    @PostMapping
    public ResponseEntity<StudentResponseDto> addStudent(@Valid @RequestBody StudentCreateDto dto) {
        Student student = new Student();
        student.setId(IdGenerator.nextId());
        student.setFullName(dto.getFullName());
        student.setCourse(dto.getCourse());
        students.put(student.getId(), student);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(student));
    }
    @DeleteMapping
    public ResponseEntity<StudentResponseDto> deleteStudentById(@RequestParam long id) {
        Student student = students.get(id);
        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        students.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(student));
    }
    @PutMapping
    public ResponseEntity<StudentResponseDto> updateStudent(@RequestParam long id, @Valid @RequestBody StudentCreateDto dto){
        Student student = students.get(id);
        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        student.setFullName(dto.getFullName());
        student.setCourse(dto.getCourse());
        return ResponseEntity.ok(toDto(student));
    }
}
