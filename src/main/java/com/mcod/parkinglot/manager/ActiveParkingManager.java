package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.ActiveParking;
import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.entity.Vehicle;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.repository.ActiveParkingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ActiveParkingManager {

    private final ActiveParkingRepository activeParkingRepository;

    public void checkVehicleNotParked(Vehicle vehicle) {
        if (activeParkingRepository.existsByVehicleId(vehicle.getId())) {
            throw new InvalidStateException("Vehicle is already parked: " + vehicle.getRegistrationNumber());
        }
    }

    public void checkSpotFree(Spot spot) {
        if (activeParkingRepository.existsBySpotId(spot.getId())) {
            throw new InvalidStateException("Spot was taken, please retry: " + spot.getLabel());
        }
    }

    public ActiveParking create(Spot spot, Vehicle vehicle, LocalDateTime startTime) {
        return activeParkingRepository.save(ActiveParking.builder()
                .spot(spot)
                .vehicle(vehicle)
                .startTime(startTime)
                .build());
    }

    public ActiveParking get(Long id) {
        return activeParkingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Parking not found: " + id));
    }

    public void delete(ActiveParking activeParking) {
        activeParkingRepository.delete(activeParking);
    }
}
