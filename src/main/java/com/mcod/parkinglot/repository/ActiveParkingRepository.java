package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.ActiveParking;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ActiveParkingRepository extends JpaRepository<ActiveParking, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from ActiveParking a where a.ticketId = :ticketId")
    Optional<ActiveParking> findByTicketIdForUpdate(@Param("ticketId") UUID ticketId);

    boolean existsByVehicleId(Long vehicleId);

    boolean existsBySpotId(Long spotId);
}
