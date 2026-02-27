package com.factory.production_optimizer.services;
import com.factory.production_optimizer.entity.Product;
import com.factory.production_optimizer.entity.ProductComposition;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.factory.production_optimizer.entity.RawMaterial;
import com.factory.production_optimizer.repository.ProductCompositionRepository;
import com.factory.production_optimizer.repository.ProductRepository;
import com.factory.production_optimizer.repository.RawMaterialRepository;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductCompositionService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;
    private final ProductCompositionRepository compositionRepository;

   public ProductComposition create(ProductComposition composition) {

    Product product = productRepository.findById(
            composition.getProduct().getId()
    ).orElseThrow(() -> new RuntimeException("Product not found"));

    RawMaterial rawMaterial = rawMaterialRepository.findById(
            composition.getRawMaterial().getId()
    ).orElseThrow(() -> new RuntimeException("Raw Material not found"));

    Optional<ProductComposition> existing =
            compositionRepository.findByProductAndRawMaterial(product, rawMaterial);

    if (existing.isPresent()) {
        ProductComposition comp = existing.get();
        comp.setQuantityRequired(composition.getQuantityRequired());
        return compositionRepository.save(comp);
    }

    composition.setProduct(product);
    composition.setRawMaterial(rawMaterial);

    return compositionRepository.save(composition);
}
}