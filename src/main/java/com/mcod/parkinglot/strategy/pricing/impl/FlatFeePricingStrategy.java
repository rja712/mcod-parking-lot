package com.mcod.parkinglot.strategy.pricing.impl;

import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.model.enums.PricingType;
import com.mcod.parkinglot.model.enums.VehicleType;
import com.mcod.parkinglot.strategy.pricing.PricingStrategy;
import com.mcod.parkinglot.strategy.pricing.params.FlatFeeParams;
import com.mcod.parkinglot.strategy.pricing.params.PricingParams;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class FlatFeePricingStrategy implements PricingStrategy {

    @Override
    public PricingType type() {
        return PricingType.FLAT_FEE;
    }

    @Override
    public BigDecimal calculate(ParkingRecord record, PricingParams params) {

        FlatFeeParams flatFeeParams = (FlatFeeParams) params;

        VehicleType vehicleType = record.getVehicle().getType();

        BigDecimal fee = flatFeeParams.feeByVehicleType().get(vehicleType);
        if (fee == null) {
            throw new InvalidStateException("No flat fee configured for vehicle type " + vehicleType);
        }
        return fee;
    }
}
