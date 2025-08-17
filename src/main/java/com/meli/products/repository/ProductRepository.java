package com.meli.products.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.meli.products.exception.ProductNotFoundException;
import com.meli.products.model.Product;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final File file = new File("src/main/resources/products.json");
    List<Product> products = new ArrayList<>();

    public void save(Product product) throws IOException {
        products.add(product);
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, product);
    }
    public List<Product> findAll() throws IOException {
        return objectMapper.readValue(file, new TypeReference<List<Product>>(){});
    }
    public Optional<Product> findById(int id) throws IOException {
        return Optional.ofNullable(
                findAll()
                .stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado"))
        );
    }
}
