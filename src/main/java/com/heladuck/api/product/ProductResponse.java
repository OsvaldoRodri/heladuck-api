package com.heladuck.api.product;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(Long id, String name, Category category, BigDecimal price, Integer stock, Boolean active, LocalDateTime createdAt) {

    public static ProductResponse from (Product p){
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getCategory(),
                p.getPrice(),
                p.getStock(),
                p.getActive(),
                p.getCreatedAt()
        );
    }
}
