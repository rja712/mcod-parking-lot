package com.mcod.parkinglot.strategy;

import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.model.enums.PricingType;

import java.math.BigDecimal;

public interface PricingStrategy {

    PricingType type();

    BigDecimal calculate(ParkingRecord record);
}
