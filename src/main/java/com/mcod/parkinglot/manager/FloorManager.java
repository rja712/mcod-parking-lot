package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.Floor;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.repository.FloorRepository;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FloorManager {

    private final FloorRepository floorRepository;

    public Floor get(@NotNull Long floorId) {
        return floorRepository.findById(floorId)
                .orElseThrow(() -> new ResourceNotFoundException("Floor not found: " + floorId));
    }
}
