package com.mcod.parkinglot.strategy.allocation;

import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.entity.Vehicle;
import com.mcod.parkinglot.model.enums.SpotAllocationType;

import java.util.Optional;

public interface SpotAllocationStrategy {

    SpotAllocationType type();

    Optional<Spot> findAndLockSpot(Vehicle vehicle);
}
