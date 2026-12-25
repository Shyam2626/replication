package com.database.replication.application.repository;

import com.database.replication.application.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository already provides findById, findAll, save, deleteById, ...
// so no custom methods are needed.
public interface ProductRepository extends JpaRepository<Product, Long> {
}
