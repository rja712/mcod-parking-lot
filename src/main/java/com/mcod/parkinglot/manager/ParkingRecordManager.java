package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.ActiveParking;
import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.repository.ParkingRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ParkingRecordManager {

    private final ParkingRecordRepository parkingRecordRepository;

    public ParkingRecord create(ActiveParking activeParking, LocalDateTime endTime) {
        return parkingRecordRepository.save(ParkingRecord.builder()
                .ticketId(activeParking.getTicketId())
                .spot(activeParking.getSpot())
                .vehicle(activeParking.getVehicle())
                .startTime(activeParking.getStartTime())
                .endTime(endTime)
                .build());
    }

    public ParkingRecord getByTicketId(UUID ticketId) {
        return parkingRecordRepository.findByTicketId(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found: " + ticketId));
    }

    public void assertSpotHasNoParkingRecord(Long spotId) {
        if (parkingRecordRepository.existsBySpotId(spotId)) {
            throw new InvalidStateException("Spot has parking history, deactivate it instead: " + spotId);
        }
    }
}
