package com.mcod.parkinglot.strategy.pricing.factory;

import com.mcod.parkinglot.model.enums.PricingType;
import com.mcod.parkinglot.strategy.pricing.PricingStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Component
public class PricingStrategyFactory {

    private final Map<PricingType, PricingStrategy> strategies;

    public PricingStrategyFactory(List<PricingStrategy> strategies) {
        this.strategies = strategies.stream()
                .collect(Collectors.toMap(PricingStrategy::type, Function.identity()));
    }

    public PricingStrategy get(PricingType type) {
        return strategies.get(type);
    }
}
