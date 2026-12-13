package com.mcod.parkinglot.strategy.allocation.factory;

import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.model.enums.SpotAllocationType;
import com.mcod.parkinglot.strategy.allocation.SpotAllocationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SpotAllocationStrategyFactory {

    private final List<SpotAllocationStrategy> strategies;

    public SpotAllocationStrategy get(SpotAllocationType type) {

        return strategies.stream()
                .filter(strategy -> strategy.type() == type)
                .findFirst()
                .orElseThrow(() -> new InvalidStateException("No spot allocation strategy for type " + type));
    }
}
