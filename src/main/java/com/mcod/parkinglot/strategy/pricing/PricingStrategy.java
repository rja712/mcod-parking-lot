package com.mcod.parkinglot.strategy.pricing;

import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.model.enums.PricingType;

import java.math.BigDecimal;

public interface PricingStrategy {

    PricingType type();

    BigDecimal calculate(ParkingRecord record);
}
