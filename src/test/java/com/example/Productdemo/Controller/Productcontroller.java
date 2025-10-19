package com.example.Productdemo.Controller;

import com.example.Productdemo.Dto.Productdto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")

public class Productcontroller {

    private List<Productdto> products = new ArrayList<>();

    // PostData
    @PostMapping
    public String addProduct(@Valid @RequestBody Productdto productdto) {
        products.add(productdto);
        return "Product added successfully" + productdto.getProductName();
    }

    // GetALL Data
    @GetMapping
    public List<Productdto> getAllProducts() {
        return products;
    }

    // Search Product by Category and Name
    @GetMapping("/search")
    public List<Productdto> searchProductsByCategory(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category) {

        return products.stream()
                .filter(product -> (name == null || product.getProductName().equalsIgnoreCase(name)) &&
                        (category == null || product.getCategory().equalsIgnoreCase(category)))
                .collect(Collectors.toList());
    }

    // optional : Getproduct by category
    @GetMapping("/category/{category}")
    public List<Productdto> getProductsByCategory(@PathVariable String category) {
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    // Delete product by Name
    @DeleteMapping("/{name}")
    public String deleteProductByName(@PathVariable String name) {
        products.removeIf(product -> product.getProductName().equalsIgnoreCase(name));
        return "Product with name " + name + " deleted successfully.";
    }

}
