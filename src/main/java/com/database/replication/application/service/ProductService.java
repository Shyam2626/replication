package com.database.replication.application.service;

import com.database.replication.application.dto.CreateProductRequest;
import com.database.replication.application.entity.Product;
import com.database.replication.application.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor   // constructor injection for the final field below
public class ProductService {

    private final ProductRepository productRepository;

    // readOnly = true  -> QueryRouter returns REPLICA_1 / REPLICA_2
    @Transactional(readOnly = true)
    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product " + id + " not found"));
    }

    // readOnly = true  -> replicas
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // read-write transaction -> QueryRouter returns MASTER
    @Transactional
    public Product saveProduct(CreateProductRequest request) {
        Product product = new Product(request.name(), request.price(), request.manufacturer());
        return productRepository.save(product);
    }
}
