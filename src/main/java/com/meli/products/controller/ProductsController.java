package com.meli.products.controller;

import com.meli.products.model.Product;
import com.meli.products.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/products")
@Log4j2
@Tag(name = "Products", description = "Rota de produtos")
public class ProductsController {

    private final ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping
    public ResponseEntity<String> save(@RequestBody @Valid Product product) throws IOException {
        productService.save(product);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public List<Product> getAll() throws IOException {
       return productService.getAll();
    }

    @GetMapping("/{id}")
    public Optional<Product> getProductById(@PathVariable int id) throws IOException {
        return productService.getProductById(id);
    }
}
