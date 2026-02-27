package com.factory.production_optimizer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.factory.production_optimizer.entity.Product;
import com.factory.production_optimizer.entity.ProductComposition;
import com.factory.production_optimizer.entity.RawMaterial;

public interface ProductCompositionRepository extends JpaRepository<ProductComposition, Long> {
    Optional<ProductComposition> findByProductAndRawMaterial(Product product, RawMaterial rawMaterial);
}