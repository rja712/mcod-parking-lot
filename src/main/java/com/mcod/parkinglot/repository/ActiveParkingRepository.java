package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.ActiveParking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActiveParkingRepository extends JpaRepository<ActiveParking, Long> {

    boolean existsByVehicleId(Long vehicleId);

    boolean existsBySpotId(Long spotId);
}
