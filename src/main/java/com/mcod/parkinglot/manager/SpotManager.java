package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.model.enums.SpotDimension;
import com.mcod.parkinglot.repository.SpotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
public class SpotManager {

    private final SpotRepository spotRepository;

    public List<Spot> findFreeSpots(SpotDimension dimension, int limit) {
        return spotRepository.findFreeSpots(dimension, PageRequest.of(0, limit));
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Spot lockActive(Long spotId) {

        boolean active = spotRepository.findActiveById(spotId)
                .orElseThrow(() -> new ResourceNotFoundException("Spot not found: " + spotId));

        if (!active) {
            throw new InvalidStateException("Spot is not active: " + spotId);
        }

        Spot spot = spotRepository.findByIdForUpdate(spotId)
                .orElseThrow(() -> new ResourceNotFoundException("Spot not found: " + spotId));

        if (!spot.isActive()) {
            throw new InvalidStateException("Spot is not active: " + spot.getLabel());
        }
        return spot;
    }
}
