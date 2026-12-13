package com.mcod.parkinglot.service;

import com.mcod.parkinglot.entity.*;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.manager.ActiveParkingManager;
import com.mcod.parkinglot.manager.BillingManager;
import com.mcod.parkinglot.manager.ParkingRecordManager;
import com.mcod.parkinglot.manager.SpotManager;
import com.mcod.parkinglot.manager.VehicleManager;
import com.mcod.parkinglot.mapper.ParkingMapper;
import com.mcod.parkinglot.model.enums.PricingType;
import com.mcod.parkinglot.model.enums.SpotAllocationType;
import com.mcod.parkinglot.model.request.ParkRequest;
import com.mcod.parkinglot.model.response.ParkResponse;
import com.mcod.parkinglot.model.response.UnparkResponse;
import com.mcod.parkinglot.strategy.allocation.factory.SpotAllocationStrategyFactory;
import com.mcod.parkinglot.strategy.pricing.factory.PricingStrategyFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class ParkingService {

    private final VehicleManager vehicleManager;
    private final SpotManager spotManager;
    private final ActiveParkingManager activeParkingManager;
    private final ParkingRecordManager parkingRecordManager;
    private final BillingManager billingManager;

    private final SpotAllocationStrategyFactory spotAllocationStrategyFactory;
    private final PricingStrategyFactory pricingStrategyFactory;

    private final ParkingMapper parkingMapper;
    private final TransactionTemplate transactionTemplate;

    public ParkResponse park(ParkRequest request) {

        Vehicle vehicle = vehicleManager.getOrCreate(request.getRegistrationNumber(), request.getVehicleType());

        activeParkingManager.checkVehicleNotParked(vehicle);

        Long spotId = spotAllocationStrategyFactory.get(SpotAllocationType.FIRST_FREE)
                .findSpot(vehicle)
                .map(Spot::getId)
                .orElseThrow(() -> new InvalidStateException("No free spot for vehicle type " + vehicle.getType()));

        return transactionTemplate.execute(tx -> {
            Spot spot = spotManager.lockActive(spotId);

            activeParkingManager.checkSpotFree(spot);

            ActiveParking activeParking = activeParkingManager.create(spot, vehicle, LocalDateTime.now());

            log.info("Vehicle {} parked at spot {}", vehicle.getRegistrationNumber(), spot.getLabel());
            return parkingMapper.toParkResponse(activeParking);
        });
    }

    public UnparkResponse unpark(Long parkingId) {

        return transactionTemplate.execute(tx -> {
            ActiveParking activeParking = activeParkingManager.get(parkingId);

            ParkingRecord record = parkingRecordManager.create(activeParking, LocalDateTime.now());

            activeParkingManager.delete(activeParking);

            BigDecimal amount = pricingStrategyFactory.get(PricingType.FLAT_FEE).calculate(record);

            Billing billing = billingManager.create(record, amount);

            log.info("Parking {} closed, bill {} is {}", record.getId(), amount, billing.getStatus());
            return parkingMapper.toUnparkResponse(record, billing);
        });
    }
}
