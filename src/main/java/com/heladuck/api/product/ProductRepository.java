package com.heladuck.api.product;

import org.springframework.data.jpa.repository.JpaRepository;
import com.heladuck.api.product.Category;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase (String text);
    List<Product> findByStockLessThan (Integer limit);
    List<Product> findByCategory (Category categoryName);

}
