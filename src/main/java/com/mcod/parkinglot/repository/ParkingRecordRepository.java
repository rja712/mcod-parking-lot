package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.ParkingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ParkingRecordRepository extends JpaRepository<ParkingRecord, Long> {

    Optional<ParkingRecord> findByTicketId(UUID ticketId);

    boolean existsBySpotId(Long spotId);
}
