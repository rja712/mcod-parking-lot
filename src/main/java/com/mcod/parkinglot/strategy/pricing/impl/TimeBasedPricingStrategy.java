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
import java.time.Duration;

@Component
@RequiredArgsConstructor
public class TimeBasedPricingStrategy implements PricingStrategy {

    private final PricingStrategyConfigManager pricingStrategyConfigManager;
    private final ObjectMapper objectMapper;

    @Override
    public PricingType type() {
        return PricingType.TIME_BASED;
    }

    @Override
    public BigDecimal calculate(ParkingRecord record) {

        PricingStrategyConfig config = pricingStrategyConfigManager.getByStrategyType(type());

        Map<VehicleType, BigDecimal> ratePerHourByVehicleType = parseParams(config.getParams());

        VehicleType vehicleType = record.getVehicle().getType();

        BigDecimal ratePerHour = ratePerHourByVehicleType.get(vehicleType);
        if (ratePerHour == null) {
            throw new InvalidStateException("No hourly rate configured for vehicle type " + vehicleType);
        }

        long minutes = Duration.between(record.getStartTime(), record.getEndTime()).toMinutes();
        long billedHours = Math.max(1, (minutes + 59) / 60);

        return ratePerHour.multiply(BigDecimal.valueOf(billedHours));
    }

    private Map<VehicleType, BigDecimal> parseParams(String params) {
        try {
            return objectMapper.readValue(params, new TypeReference<>() {});
        } catch (JsonProcessingException e) {
            throw new InvalidStateException("Invalid time based params: " + params);
        }
    }
}
