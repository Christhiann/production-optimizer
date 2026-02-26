package com.factory.production_optimizer.services;

import org.springframework.stereotype.Service;
import java.util.List;
import com.factory.production_optimizer.entity.Product;
import com.factory.production_optimizer.repository.ProductRepository;

@Service
public class ProductService {
     private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product save(Product product) {
        return repository.save(product);
    }
    
}
