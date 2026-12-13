package com.mcod.parkinglot.strategy.allocation.impl;

import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.entity.Vehicle;
import com.mcod.parkinglot.manager.SpotManager;
import com.mcod.parkinglot.model.enums.SpotAllocationType;
import com.mcod.parkinglot.model.enums.SpotDimension;
import com.mcod.parkinglot.strategy.allocation.SpotAllocationStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class FirstFreeSpotAllocationStrategy implements SpotAllocationStrategy {

    private final SpotManager spotManager;

    @Override
    public SpotAllocationType type() {
        return SpotAllocationType.FIRST_FREE;
    }

    @Override
    public Optional<Spot> findSpot(Vehicle vehicle) {

        SpotDimension dimension = switch (vehicle.getType()) {
            case BIKE -> SpotDimension.S;
            case CAR -> SpotDimension.M;
            case TRUCK -> SpotDimension.L;
        };

        return spotManager.findFreeSpots(dimension, 1)
                .stream()
                .findFirst();
    }
}
