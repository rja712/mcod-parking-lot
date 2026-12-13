package com.mcod.parkinglot.service;

import com.mcod.parkinglot.entity.*;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.manager.ActiveParkingManager;
import com.mcod.parkinglot.manager.BillingManager;
import com.mcod.parkinglot.manager.ParkingRecordManager;
import com.mcod.parkinglot.manager.VehicleManager;
import com.mcod.parkinglot.mapper.ParkingMapper;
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
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ParkingService {

    private final VehicleManager vehicleManager;
    private final ActiveParkingManager activeParkingManager;
    private final ParkingRecordManager parkingRecordManager;
    private final BillingManager billingManager;

    private final SpotAllocationStrategyFactory spotAllocationStrategyFactory;
    private final PricingStrategyFactory pricingStrategyFactory;

    private final ParkingMapper parkingMapper;
    private final TransactionTemplate transactionTemplate;

    public ParkResponse park(ParkRequest request) {

        Vehicle vehicle = vehicleManager.getOrCreate(request.getRegistrationNumber(), request.getVehicleType());
        activeParkingManager.assertVehicleNotAlreadyParked(vehicle.getId());

        return transactionTemplate.execute(tx -> {

            Spot spot = spotAllocationStrategyFactory.get(SpotAllocationType.FIRST_FREE)
                    .findAndLockSpot(vehicle)
                    .orElseThrow(() -> new InvalidStateException("No free spot for vehicle type " + vehicle.getType()));

            ActiveParking activeParking = activeParkingManager.create(spot, vehicle, LocalDateTime.now());

            log.info("Vehicle {} parked at spot {}", vehicle.getRegistrationNumber(), spot.getLabel());
            return parkingMapper.toParkResponse(activeParking);
        });
    }

    public UnparkResponse unpark(UUID ticketId) {

        return transactionTemplate.execute(tx -> {

            Optional<ActiveParking> activeParking = activeParkingManager.findAndLockByTicketId(ticketId);

            if (activeParking.isEmpty()) {
                ParkingRecord record = parkingRecordManager.getByTicketId(ticketId);
                Billing billing = billingManager.get(record.getId());

                log.info("Ticket {} already closed, returning existing bill", ticketId);
                return parkingMapper.toUnparkResponse(record, billing);
            }

            ParkingRecord record = parkingRecordManager.create(activeParking.get(), LocalDateTime.now());

            activeParkingManager.delete(activeParking.get().getId());

            BigDecimal amount = pricingStrategyFactory
                    .getActive()
                    .calculate(record);

            Billing billing = billingManager.create(record.getId(), amount);

            log.info("Ticket {} closed, bill {} is {}", ticketId, amount, billing.getStatus());
            return parkingMapper.toUnparkResponse(record, billing);
        });
    }
}
