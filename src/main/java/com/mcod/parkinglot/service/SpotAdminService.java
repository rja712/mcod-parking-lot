package com.mcod.parkinglot.service;

import com.mcod.parkinglot.entity.Floor;
import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.manager.ActiveParkingManager;
import com.mcod.parkinglot.manager.FloorManager;
import com.mcod.parkinglot.manager.ParkingRecordManager;
import com.mcod.parkinglot.manager.SpotManager;
import com.mcod.parkinglot.mapper.SpotMapper;
import com.mcod.parkinglot.model.request.SpotRequest;
import com.mcod.parkinglot.model.response.SpotResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SpotAdminService {

    private final SpotManager spotManager;
    private final FloorManager floorManager;
    private final ActiveParkingManager activeParkingManager;
    private final ParkingRecordManager parkingRecordManager;

    private final SpotMapper spotMapper;
    private final TransactionTemplate transactionTemplate;

    public SpotResponse create(SpotRequest request) {

        spotManager.assertLabelNameIsAvailable(request.getLabel());

        Floor floor = floorManager.get(request.getFloorId());

        Spot spot = spotManager.create(Spot.builder()
                .label(request.getLabel())
                .dimension(request.getDimension())
                .description(request.getDescription())
                .floor(floor)
                .active(request.getActive())
                .build());

        log.info("Spot {} created on floor {}", spot.getLabel(), floor.getId());

        return spotMapper.toSpotResponse(spot);
    }

    public List<SpotResponse> list(Boolean activeFlag) {

        List<Spot> spotList = spotManager.findAll()
                .stream()
                .filter(spot -> spot.isActive() == activeFlag)
                .toList();

        return spotMapper.toSpotResponses(spotList);
    }

    public SpotResponse get(Long spotId) {
        return spotMapper.toSpotResponse(spotManager.get(spotId));
    }

    public SpotResponse update(Long spotId, SpotRequest request) {

        activeParkingManager.assertSpotIsFree(spotId);
        spotManager.assertLabelNameIsAvailable(request.getLabel(), spotId);

        return transactionTemplate.execute(tx -> {

            Spot spot = spotManager.findByIdForUpdate(spotId);

            activeParkingManager.assertSpotIsFree(spotId);
            spotManager.assertLabelNameIsAvailable(request.getLabel(), spotId);

            Floor floor = floorManager.get(request.getFloorId());

            spot.setLabel(request.getLabel());
            spot.setDimension(request.getDimension());
            spot.setDescription(request.getDescription());
            spot.setFloor(floor);
            spot.setActive(request.getActive());

            log.info("Spot {} updated", spotId);
            return spotMapper.toSpotResponse(spot);
        });
    }

    public void delete(Long spotId) {

        activeParkingManager.assertSpotIsFree(spotId);
        parkingRecordManager.assertSpotHasNoParkingRecord(spotId);

        transactionTemplate.executeWithoutResult(tx -> {

            spotManager.findByIdForUpdate(spotId);

            activeParkingManager.assertSpotIsFree(spotId);
            parkingRecordManager.assertSpotHasNoParkingRecord(spotId);

            spotManager.delete(spotId);

            log.info("Spot {} deleted", spotId);
        });
    }
}
