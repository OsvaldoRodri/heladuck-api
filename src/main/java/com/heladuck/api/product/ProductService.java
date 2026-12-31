package com.heladuck.api.product;



import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll(){
        List<ProductResponse> productsResponseList;
        List<Product> products;
        products = repository.findAll();
        productsResponseList = products.stream()
                .map(ProductResponse::from)
                .toList();
        return productsResponseList;
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id){

        Product found;

        found = repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product " + id + " not found")
        );

        return ProductResponse.from(found);

    }
    
}
