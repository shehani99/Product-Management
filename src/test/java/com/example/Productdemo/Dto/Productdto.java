package com.example.Productdemo.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Productdto {
    @NotBlank(message = "Product anme is required")
    private String ProductName;

    @NotBlank(message = "Category is required")
    private String Category;

    @NotBlank(message = "Price is required")

    @Min(value = 1, message = "Price must be grater than 0")
    private double Price;

    @Min(value = 1, message = "Quantity must be grater than 0")
    private int Quantity;

    // Getters and Setters
    public String getProductName() {
        return this.ProductName;
    }

    public void setProdcutName(String ProdcutName) {
        this.ProductName = ProdcutName;
    }

    public String getCategory() {
        return this.Category;
    }

    public void setCategory(String category) {
        this.Category = category;
    }

    public double getPrice() {
        return this.Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
    }

    public int getQuantity() {
        return this.Quantity;
    }

    public void setQuantity(int Quantity) {
        this.Quantity = Quantity;
    }
}
