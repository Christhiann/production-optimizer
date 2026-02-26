package com.factory.production_optimizer.services;

import com.factory.production_optimizer.dto.ProductionSuggestionDTO;
import com.factory.production_optimizer.entity.Product;
import com.factory.production_optimizer.entity.ProductComposition;
import com.factory.production_optimizer.entity.RawMaterial;
import com.factory.production_optimizer.repository.ProductRepository;
import com.factory.production_optimizer.repository.RawMaterialRepository;
import java.math.RoundingMode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ProductionOptimizationService {

    private final ProductRepository productRepository;
    private final RawMaterialRepository rawMaterialRepository;

    public List<ProductionSuggestionDTO> calculateBestProduction() {

        // Buscar todos os produtos
        List<Product> products = new ArrayList<>(productRepository.findAllWithCompositions());

        // Ordenar por preço DESC (maior lucro primeiro)
        products.sort(Comparator.comparing(Product::getPrice).reversed());

        // Buscar estoque atual
        List<RawMaterial> stockList = rawMaterialRepository.findAll();

        // Criar mapa de estoque mutável
        Map<Long, BigDecimal> availableStock = new HashMap<>();
        for (RawMaterial rm : stockList) {
            availableStock.put(rm.getId(), rm.getQuantityInStock());
        }

        // Lista de resultado
        List<ProductionSuggestionDTO> suggestions = new ArrayList<>();

        // Algoritmo Guloso
        for (Product product : products) {

            int maxUnits = calculateMaxUnits(product.getCompositions(), availableStock);

            if (maxUnits > 0) {

                // Atualizar estoque simulado
                updateStock(product.getCompositions(), availableStock, maxUnits);

                suggestions.add(
                        ProductionSuggestionDTO.builder()
                                .productCode(product.getCode())
                                .productName(product.getName())
                                .quantityToProduce(maxUnits)
                                .totalValue(product.getPrice().multiply(BigDecimal.valueOf(maxUnits)))
                                .build()
                );
            }
        }

        return suggestions;
    }

    // Calcula quantas unidades podem ser produzidas
   private int calculateMaxUnits(List<ProductComposition> compositions,
                              Map<Long, BigDecimal> stock) {

    if (compositions == null || compositions.isEmpty()) {
        return 0;
    }

    int maxUnits = Integer.MAX_VALUE;

    for (ProductComposition comp : compositions) {

        BigDecimal available = stock.get(comp.getRawMaterial().getId());
        BigDecimal required = comp.getQuantityRequired();

        if (available == null || available.compareTo(required) < 0) {
            return 0;
        }

        int possibleUnits = available
                .divide(required, 0, RoundingMode.DOWN)
                .intValue();

        maxUnits = Math.min(maxUnits, possibleUnits);
    }

    return maxUnits;
}

    // Atualiza estoque simulado
    private void updateStock(List<ProductComposition> compositions,
                             Map<Long, BigDecimal> stock,
                             int unitsProduced) {

        for (ProductComposition comp : compositions) {

            Long rawMaterialId = comp.getRawMaterial().getId();
            BigDecimal requiredTotal = comp.getQuantityRequired()
                    .multiply(BigDecimal.valueOf(unitsProduced));

            stock.put(rawMaterialId,
                    stock.get(rawMaterialId).subtract(requiredTotal));
        }
        
    }
    
}