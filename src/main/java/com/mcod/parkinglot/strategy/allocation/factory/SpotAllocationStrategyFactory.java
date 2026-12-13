package com.mcod.parkinglot.strategy.allocation.factory;

import com.mcod.parkinglot.model.enums.SpotAllocationType;
import com.mcod.parkinglot.strategy.allocation.SpotAllocationStrategy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class SpotAllocationStrategyFactory {

    private final Map<SpotAllocationType, SpotAllocationStrategy> strategies;

    public SpotAllocationStrategyFactory(List<SpotAllocationStrategy> strategies) {
        this.strategies = strategies.stream()
                .collect(Collectors.toMap(SpotAllocationStrategy::type, Function.identity()));
    }

    public SpotAllocationStrategy get(SpotAllocationType type) {
        return strategies.get(type);
    }
}
