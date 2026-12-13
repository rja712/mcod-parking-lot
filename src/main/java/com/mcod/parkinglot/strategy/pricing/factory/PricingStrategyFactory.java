package com.mcod.parkinglot.strategy.pricing.factory;

import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.manager.PricingStrategyConfigManager;
import com.mcod.parkinglot.model.enums.PricingType;
import com.mcod.parkinglot.strategy.pricing.PricingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PricingStrategyFactory {

    private final List<PricingStrategy> strategies;
    private final PricingStrategyConfigManager pricingStrategyConfigManager;

    public PricingStrategy getActive() {

        PricingType activeType = pricingStrategyConfigManager.getActive().getStrategyType();

        return strategies.stream()
                .filter(strategy -> strategy.type() == activeType)
                .findFirst()
                .orElseThrow(() -> new InvalidStateException("No pricing strategy for type " + activeType));
    }
}
