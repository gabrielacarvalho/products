package com.meli.products.service;

import com.meli.products.model.Product;
import com.meli.products.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public void save(Product product) throws IOException {
        productRepository.save(product);
    }
    public List<Product> getAll() throws IOException {
       return productRepository.findAll();
    }
    public Optional<Product> getProductById(int id) throws IOException {
        return productRepository.findById(id);
    }
}
