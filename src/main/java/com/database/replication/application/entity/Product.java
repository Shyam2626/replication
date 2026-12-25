package com.database.replication.application.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Product {

    // MySQL AUTO_INCREMENT generates the id on the master; replicas get the same id via replication.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    // BigDecimal for money: double has rounding errors (0.1 + 0.2 != 0.3).
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column
    private String manufacturer;

    public Product(String name, BigDecimal price, String manufacturer) {
        this.name = name;
        this.price = price;
        this.manufacturer = manufacturer;
    }
}
