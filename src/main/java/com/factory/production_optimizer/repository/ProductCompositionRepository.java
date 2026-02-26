package com.factory.production_optimizer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.factory.production_optimizer.entity.ProductComposition;

public interface ProductCompositionRepository extends JpaRepository<ProductComposition, Long> {
}