package com.example.Productdemo.controller;

import com.example.Productdemo.dto.productdto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
public class productcontroller {

    private final List<productdto> products = new ArrayList<>();

    // Add product
    @PostMapping
    public String addProduct(@Valid @RequestBody productdto product) {
        products.add(product);
        return "Product added successfully: " + product.getProductName();
    }

    // Get all products
    @GetMapping
    public List<productdto> getAllProducts() {
        return products;
    }

    // Search products by name or category
    @GetMapping("/search")
    public List<productdto> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category) {

        return products.stream()
                .filter(product -> (name == null || product.getProductName().equalsIgnoreCase(name)) &&
                        (category == null || product.getCategory().equalsIgnoreCase(category)))
                .collect(Collectors.toList());
    }

    // Get products by category
    @GetMapping("/category/{category}")
    public List<productdto> getProductsByCategory(@PathVariable String category) {
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Delete product by name
    @DeleteMapping("/{name}")
    public String deleteProductByName(@PathVariable String name) {
        boolean removed = products.removeIf(product -> product.getProductName().equalsIgnoreCase(name));
        return removed ? "Product with name " + name + " deleted successfully."
                : "No product found with name " + name;
    }
}
