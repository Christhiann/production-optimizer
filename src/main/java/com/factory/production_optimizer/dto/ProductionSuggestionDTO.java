package com.factory.production_optimizer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductionSuggestionDTO {

    private String productCode;
    private String productName;
    private Integer quantityToProduce;
    private BigDecimal totalValue;
}