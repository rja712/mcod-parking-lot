package com.mcod.parkinglot.strategy;

import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.model.enums.PricingType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Slf4j
@Component
public class FlatFeePricingStrategy implements PricingStrategy {

    private static final BigDecimal FLAT_FEE = new BigDecimal("100.00");

    @Override
    public PricingType type() {
        return PricingType.FLAT_FEE;
    }

    @Override
    public BigDecimal calculate(ParkingRecord record) {
        return FLAT_FEE;
    }
}
