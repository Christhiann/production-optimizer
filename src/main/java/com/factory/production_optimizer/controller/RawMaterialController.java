package com.factory.production_optimizer.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.factory.production_optimizer.entity.RawMaterial;
import com.factory.production_optimizer.services.RawMaterialService;

@RestController
@RequestMapping("/raw-materials")
public class RawMaterialController {

    private final RawMaterialService service;

    public RawMaterialController(RawMaterialService service) {
        this.service = service;
    }

    @GetMapping
    public List<RawMaterial> findAll() {
        return service.findAll();
    }

    @PostMapping
    public RawMaterial save(@RequestBody RawMaterial rawMaterial) {
        return service.save(rawMaterial);
    }
}