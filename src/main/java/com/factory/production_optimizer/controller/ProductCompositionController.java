package com.factory.production_optimizer.controller;
import com.factory.production_optimizer.entity.ProductComposition;
import com.factory.production_optimizer.repository.ProductCompositionRepository;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/compositions")
@RequiredArgsConstructor
public class ProductCompositionController {

    private final ProductCompositionRepository repository;

    @PostMapping
    public ProductComposition create(@RequestBody ProductComposition comp) {
        return repository.save(comp);
    }

    @GetMapping
    public List<ProductComposition> list() {
        return repository.findAll();
    }
}