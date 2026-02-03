package com.example.lab_3.DTO.Todo;

import jakarta.validation.constraints.NotBlank;

public class TodoCreateDto {
    @NotBlank
    private String title;
    @NotBlank
    private Boolean completed;

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Boolean getCompleted() {
        return completed;
    }
    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }
}
