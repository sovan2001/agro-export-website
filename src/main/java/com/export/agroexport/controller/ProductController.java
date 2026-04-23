package com.export.agroexport.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.export.agroexport.repository.ProductRepository;
import com.export.agroexport.model.Product;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }
}
