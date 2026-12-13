package com.mcod.parkinglot.strategy.pricing.impl;

import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.model.enums.PricingType;
import com.mcod.parkinglot.model.enums.SpotDimension;
import com.mcod.parkinglot.strategy.pricing.PricingStrategy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Slf4j
@Component
public class FlatFeePricingStrategy implements PricingStrategy {

    @Override
    public PricingType type() {
        return PricingType.FLAT_FEE;
    }

    @Override
    public BigDecimal calculate(ParkingRecord record) {
        return switch (record.getVehicle().getType()) {
            case BIKE -> new BigDecimal("40.00");
            case CAR -> new BigDecimal("100.00");
            case TRUCK -> new BigDecimal("250.00");
        };
    }
}
