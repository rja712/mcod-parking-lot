package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.PricingStrategyConfig;
import com.mcod.parkinglot.model.enums.PricingType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PricingStrategyConfigRepository extends JpaRepository<PricingStrategyConfig, Long> {

    Optional<PricingStrategyConfig> findByActiveTrue();

    Optional<PricingStrategyConfig> findByStrategyType(PricingType strategyType);
}
