package com.example.lab_3.DTO.Student;

import jakarta.validation.constraints.NotBlank;

public class StudentCreateDto {
    @NotBlank
    private String fullName;
    @NotBlank
    private Integer course;
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public void setCourse(Integer course) {
        this.course = course;
    }
    public String getFullName() {
        return fullName;
    }
    public Integer getCourse() {
        return course;
    }
}
