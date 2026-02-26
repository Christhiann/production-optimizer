package com.factory.production_optimizer;

import com.factory.production_optimizer.dto.ProductionSuggestionDTO;


import com.factory.production_optimizer.entity.*;
import com.factory.production_optimizer.repository.*;
import com.factory.production_optimizer.services.ProductionOptimizationService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

class ProductionOptimizationServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private RawMaterialRepository rawMaterialRepository;

    @InjectMocks
    private ProductionOptimizationService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldCalculateCorrectProductionBasedOnStock() {

        //(cenário)
        RawMaterial iron = RawMaterial.builder()
                .id(1L)
                .code("RM01")
                .name("Iron")
                .quantityInStock(new BigDecimal("1000"))
                .unit("g")
                .build();

        Product product = Product.builder()
                .id(1L)
                .code("P001")
                .name("Product A")
                .price(new BigDecimal("100"))
                .build();

        ProductComposition composition = ProductComposition.builder()
                .id(1L)
                .product(product)
                .rawMaterial(iron)
                .quantityRequired(new BigDecimal("10"))
                .build();

        product.setCompositions(List.of(composition));

        when(productRepository.findAllWithCompositions())
                .thenReturn(List.of(product));

        when(rawMaterialRepository.findAll())
                .thenReturn(List.of(iron));

        // (executa)
        var result = service.calculateBestProduction();

        //(verifica)
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getQuantityToProduce()).isEqualTo(100);
        assertThat(result.get(0).getTotalValue())
                .isEqualByComparingTo(new BigDecimal("10000"));
    }
	@Test
void shouldPrioritizeMoreExpensiveProductWhenCompetingForSameRawMaterial() {

    // ===== Raw Material =====
    RawMaterial iron = RawMaterial.builder()
            .id(1L)
            .code("RM01")
            .name("Iron")
            .quantityInStock(new BigDecimal("100"))
            .unit("g")
            .build();

    // ===== Product A  =====
    Product productA = Product.builder()
            .id(1L)
            .code("P001")
            .name("Product A")
            .price(new BigDecimal("100"))
            .build();

    ProductComposition compA = ProductComposition.builder()
            .id(1L)
            .product(productA)
            .rawMaterial(iron)
            .quantityRequired(new BigDecimal("10"))
            .build();

    productA.setCompositions(List.of(compA));

    // ===== Product B =====
    Product productB = Product.builder()
            .id(2L)
            .code("P002")
            .name("Product B")
            .price(new BigDecimal("50"))
            .build();

    ProductComposition compB = ProductComposition.builder()
            .id(2L)
            .product(productB)
            .rawMaterial(iron)
            .quantityRequired(new BigDecimal("10"))
            .build();

    productB.setCompositions(List.of(compB));

    // ===== Mock behavior =====
    when(productRepository.findAllWithCompositions())
            .thenReturn(List.of(productA, productB));

    when(rawMaterialRepository.findAll())
            .thenReturn(List.of(iron));

    // ===== Execute =====
    List<ProductionSuggestionDTO> result = service.calculateBestProduction();

    // ===== Assertions =====
    assertEquals(1, result.size());

    ProductionSuggestionDTO suggestion = result.get(0);

    assertEquals("P001", suggestion.getProductCode());
    assertEquals(10, suggestion.getQuantityToProduce());
}
}
