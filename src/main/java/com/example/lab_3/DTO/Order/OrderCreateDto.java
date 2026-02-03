package com.example.lab_3.DTO.Order;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class OrderCreateDto {
    @NotBlank
    private String productName;
    @Min(1)
    private Integer quantity;
    @NotBlank
    private String status;

    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
