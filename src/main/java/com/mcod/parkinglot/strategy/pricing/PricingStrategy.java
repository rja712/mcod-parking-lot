package com.mcod.parkinglot.strategy.pricing;

import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.model.enums.PricingType;
import com.mcod.parkinglot.strategy.pricing.params.PricingParams;

import java.math.BigDecimal;

public interface PricingStrategy {

    PricingType type();

    BigDecimal calculate(ParkingRecord record, PricingParams params);
}
