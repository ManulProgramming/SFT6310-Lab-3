package com.example.lab_3.Controller;

import com.example.lab_3.DTO.Course.CourseCreateDto;
import com.example.lab_3.DTO.Course.CourseResponseDto;
import com.example.lab_3.Model.IdGenerator;
import com.example.lab_3.Model.Course;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/course")
public class CourseController {
    private final Map<Long, Course> courses = new HashMap<>();
    private CourseResponseDto toDto(Course course) {
        CourseResponseDto dto = new CourseResponseDto();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setDuration(course.getDuration());
        return dto;
    }
    @GetMapping
    public ResponseEntity<List<CourseResponseDto>> getCourseByStatus(@RequestParam(value="title", required = false) String title) {
        return ResponseEntity.ok(courses.values().stream()
                .filter(t -> title == null || t.getTitle().toLowerCase().contains(title.toLowerCase()))
                .map(this::toDto)
                .toList());
    }
    @PostMapping
    public ResponseEntity<CourseResponseDto> addCourse(@Valid @RequestBody CourseCreateDto dto) {
        Course course = new Course();
        course.setId(IdGenerator.nextId());
        course.setTitle(dto.getTitle());
        course.setDuration(dto.getDuration());
        courses.put(course.getId(), course);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(course));
    }
    @DeleteMapping
    public ResponseEntity<CourseResponseDto> deleteCourseById(@RequestParam long id) {
        Course course = courses.get(id);
        if (course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        if (course.getDuration()>40){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
        courses.remove(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(toDto(course));
    }
    @PutMapping
    public ResponseEntity<CourseResponseDto> updateCourse(@RequestParam long id, @Valid @RequestBody CourseCreateDto dto){
        Course course = courses.get(id);
        if (course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        course.setTitle(dto.getTitle());
        course.setDuration(dto.getDuration());
        return ResponseEntity.ok(toDto(course));
    }
}