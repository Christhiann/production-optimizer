package com.factory.production_optimizer.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.factory.production_optimizer.entity.RawMaterial;
import com.factory.production_optimizer.repository.RawMaterialRepository;

@Service
public class RawMaterialService {

    private final RawMaterialRepository repository;

    public RawMaterialService(RawMaterialRepository repository) {
        this.repository = repository;
    }

    public List<RawMaterial> findAll() {
        return repository.findAll();
    }

    public RawMaterial save(RawMaterial rawMaterial) {
        return repository.save(rawMaterial);
    }
}