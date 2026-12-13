package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.Vehicle;
import com.mcod.parkinglot.model.enums.VehicleType;
import com.mcod.parkinglot.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VehicleManager {

    private final VehicleRepository vehicleRepository;

    public Vehicle getOrCreate(String registrationNumber, VehicleType type) {
        return vehicleRepository.findByRegistrationNumber(registrationNumber)
                .orElseGet(() -> create(registrationNumber, type));
    }

    private Vehicle create(String registrationNumber, VehicleType type) {
        try {
            return vehicleRepository.save(Vehicle.builder()
                    .registrationNumber(registrationNumber)
                    .type(type)
                    .build());
        } catch (DataIntegrityViolationException e) {
            return vehicleRepository.findByRegistrationNumber(registrationNumber)
                    .orElseThrow(() -> e);
        }
    }
}
