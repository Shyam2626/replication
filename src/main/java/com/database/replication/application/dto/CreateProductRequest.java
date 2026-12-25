package com.database.replication.application.dto;

import java.math.BigDecimal;

// JSON body for POST /products, e.g. {"name":"Phone","price":199.99,"manufacturer":"Jio"}
public record CreateProductRequest(String name, BigDecimal price, String manufacturer) {
}
