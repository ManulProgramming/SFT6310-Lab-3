package com.example.lab_3.DTO.News;

import jakarta.validation.constraints.NotBlank;

public class NewsCreateDto {
    @NotBlank
    private String title;
    @NotBlank
    private String content;
    @NotBlank
    private Boolean published;

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public Boolean getPublished() {
        return published;
    }
    public void setPublished(Boolean published) {
        this.published = published;
    }
}
