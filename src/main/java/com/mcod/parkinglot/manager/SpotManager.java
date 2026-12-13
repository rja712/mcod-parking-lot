package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.model.enums.SpotDimension;
import com.mcod.parkinglot.repository.SpotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SpotManager {

    private final SpotRepository spotRepository;

    public Spot create(Spot spot) {
        return spotRepository.save(spot);
    }

    public Spot get(Long spotId) {
        return spotRepository.findById(spotId)
                .orElseThrow(() -> new ResourceNotFoundException("Spot not found: " + spotId));
    }

    public List<Spot> findAll() {
        return spotRepository.findAll();
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Optional<Spot> findFirstFreeByDimensionForUpdateSkipLocked(SpotDimension dimension) {
        return spotRepository.findFirstFreeByDimensionForUpdateSkipLocked(dimension.name());
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public Spot findByIdForUpdate(Long spotId) {
        return spotRepository.findByIdForUpdate(spotId)
                .orElseThrow(() -> new ResourceNotFoundException("Spot not found: " + spotId));
    }

    public void delete(Long spotId) {
        spotRepository.deleteById(spotId);
    }

    public void assertLabelNameIsAvailable(String label) {
        if (spotRepository.existsByLabel(label)) {
            throw new InvalidStateException("Label already exists: " + label);
        }
    }

    public void assertLabelNameIsAvailable(String label, Long spotId) {
        if (spotRepository.existsByLabelAndIdNot(label, spotId)) {
            throw new InvalidStateException("Label already exists: " + label);
        }
    }
}
