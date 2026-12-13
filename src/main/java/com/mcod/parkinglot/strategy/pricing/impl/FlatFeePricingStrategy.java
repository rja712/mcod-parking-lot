package com.mcod.parkinglot.strategy.pricing.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.entity.PricingStrategyConfig;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.manager.PricingStrategyConfigManager;
import com.mcod.parkinglot.model.enums.PricingType;
import com.mcod.parkinglot.model.enums.VehicleType;
import com.mcod.parkinglot.strategy.pricing.PricingStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class FlatFeePricingStrategy implements PricingStrategy {

    private final PricingStrategyConfigManager pricingStrategyConfigManager;
    private final ObjectMapper objectMapper;

    @Override
    public PricingType type() {
        return PricingType.FLAT_FEE;
    }

    @Override
    public BigDecimal calculate(ParkingRecord record) {

        PricingStrategyConfig config = pricingStrategyConfigManager.getByStrategyType(type());

        Map<VehicleType, BigDecimal> feeByVehicleType = parseParams(config.getParams());

        VehicleType vehicleType = record.getVehicle().getType();

        BigDecimal fee = feeByVehicleType.get(vehicleType);
        if (fee == null) {
            throw new InvalidStateException("No flat fee configured for vehicle type " + vehicleType);
        }
        return fee;
    }

    private Map<VehicleType, BigDecimal> parseParams(String params) {
        try {
            return objectMapper.readValue(params, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new InvalidStateException("Invalid flat fee params: " + params);
        }
    }
}
