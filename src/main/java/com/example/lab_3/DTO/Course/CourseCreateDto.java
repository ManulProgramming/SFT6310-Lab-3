package com.example.lab_3.DTO.Course;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CourseCreateDto {
    @NotBlank
    private String title;
    @Min(1)
    private Integer duration;

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Integer getDuration() {
        return duration;
    }
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}
