package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.ActiveParking;
import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.entity.Vehicle;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.exception.SpotUnavailableException;
import com.mcod.parkinglot.repository.ActiveParkingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ActiveParkingManager {

    private final ActiveParkingRepository activeParkingRepository;

    public ActiveParking create(Spot spot, Vehicle vehicle, LocalDateTime startTime) {
        return activeParkingRepository.save(ActiveParking.builder()
                .ticketId(UUID.randomUUID())
                .spot(spot)
                .vehicle(vehicle)
                .startTime(startTime)
                .build());
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Optional<ActiveParking> findByTicketIdForUpdate(UUID ticketId) {
        return activeParkingRepository.findByTicketIdForUpdate(ticketId);
    }

    public void delete(Long activeParkingId) {
        activeParkingRepository.deleteById(activeParkingId);
    }

    public void assertVehicleNotAlreadyParked(Long vehicleId) {
        if (activeParkingRepository.existsByVehicleId(vehicleId)) {
            throw new InvalidStateException("Vehicle is already parked: " + vehicleId);
        }
    }

    public void assertSpotIsFree(Long spotId) {
        if (activeParkingRepository.existsBySpotId(spotId)) {
            throw new SpotUnavailableException("Spot is occupied: " + spotId);
        }
    }
}
