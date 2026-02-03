package com.example.lab_3.DTO.Product;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ProductCreateDto {
    @NotNull
    private String name;
    @Min(0)
    private Double price;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Double getPrice() {
        return price;
    }
    public void setPrice(Double price) {
        this.price = price;
    }
}
