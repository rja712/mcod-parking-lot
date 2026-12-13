package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.ActiveParking;
import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.entity.Vehicle;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.exception.SpotUnavailableException;
import com.mcod.parkinglot.repository.ActiveParkingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ActiveParkingManager {

    private final ActiveParkingRepository activeParkingRepository;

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

    public ActiveParking create(Spot spot, Vehicle vehicle, LocalDateTime startTime) {
        return activeParkingRepository.save(ActiveParking.builder()
                .spot(spot)
                .vehicle(vehicle)
                .startTime(startTime)
                .build());
    }

    public ActiveParking get(Long activeParkingId) {
        return activeParkingRepository.findById(activeParkingId)
                .orElseThrow(() -> new ResourceNotFoundException("Parking not found: " + activeParkingId));
    }

    public void delete(Long activeParkingId) {
        activeParkingRepository.deleteById(activeParkingId);
    }
}
