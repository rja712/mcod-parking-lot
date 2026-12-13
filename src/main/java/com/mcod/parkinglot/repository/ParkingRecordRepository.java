package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.ParkingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingRecordRepository extends JpaRepository<ParkingRecord, Long> {

    boolean existsBySpotId(Long spotId);
}
