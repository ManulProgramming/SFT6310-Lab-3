package com.example.lab_3.DTO.Book;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class BookCreateDto {
    @NotBlank
    private String title;
    private String author;
    @Min(0)
    private Integer year;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public Integer getYear() {
        return year;
    }
    public void setYear(Integer year) {
        this.year = year;
    }
}
