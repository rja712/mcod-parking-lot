package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.ActiveParking;
import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.repository.ParkingRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ParkingRecordManager {

    private final ParkingRecordRepository parkingRecordRepository;

    public ParkingRecord create(ActiveParking activeParking, LocalDateTime endTime) {
        return parkingRecordRepository.save(ParkingRecord.builder()
                .id(activeParking.getId())
                .spot(activeParking.getSpot())
                .vehicle(activeParking.getVehicle())
                .startTime(activeParking.getStartTime())
                .endTime(endTime)
                .build());
    }

    public void assertSpotHasNoParkingRecord(Long spotId) {
        if (parkingRecordRepository.existsBySpotId(spotId)) {
            throw new InvalidStateException("Spot has parking history, deactivate it instead: " + spotId);
        }
    }
}
