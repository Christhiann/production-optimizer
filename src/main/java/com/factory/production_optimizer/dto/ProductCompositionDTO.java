package com.factory.production_optimizer.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
@Data
@Builder
@AllArgsConstructor

public class ProductCompositionDTO {

    private Long id;
    private BigDecimal quantityRequired;
    private String productCode;
    private String rawMaterialCode;
    
}
