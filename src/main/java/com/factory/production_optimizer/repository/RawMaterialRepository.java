package com.factory.production_optimizer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.factory.production_optimizer.entity.RawMaterial;

import java.util.Optional;

public interface RawMaterialRepository extends JpaRepository<RawMaterial, Long> {

    Optional<RawMaterial> findByCode(String code);

}