package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/category/{category}")
    public List<Product> byCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    @GetMapping("/sorted")
    public List<Product> sorted() {
        return repo.sortByPrice();
    }
    @GetMapping("/add")
    public String addSample() {
        Product p = new Product();
        p.setName("Laptop");
        p.setCategory("Electronics");
        p.setPrice(60000);

        repo.save(p);

        return "Data inserted";
    }
}