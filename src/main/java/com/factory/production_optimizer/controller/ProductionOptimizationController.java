package com.factory.production_optimizer.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.factory.production_optimizer.dto.ProductionSuggestionDTO;
import com.factory.production_optimizer.services.ProductionOptimizationService;

@RestController
@RequestMapping("/suggestions")
@RequiredArgsConstructor
public class ProductionOptimizationController {

    private final ProductionOptimizationService service;

    @GetMapping
    public List<ProductionSuggestionDTO> optimize() {
        return service.calculateBestProduction();
    }
}