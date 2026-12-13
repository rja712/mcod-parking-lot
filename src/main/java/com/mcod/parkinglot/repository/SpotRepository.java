package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.Spot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SpotRepository extends JpaRepository<Spot, Long> {

    @Query(value = """
            SELECT s.* FROM spot s
            WHERE s.active = TRUE
              AND s.dimension = :dimension
              AND NOT EXISTS (SELECT 1 FROM active_parking a WHERE a.spot_id = s.id)
            ORDER BY s.floor_id, s.id
            LIMIT 1
            FOR UPDATE SKIP LOCKED
            """, nativeQuery = true)
    Optional<Spot> findFirstFreeByDimensionForUpdateSkipLocked(@Param("dimension") String dimension);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Spot s where s.id = :spotId")
    Optional<Spot> findByIdForUpdate(@Param("spotId") Long spotId);

    boolean existsByLabel(String label);

    boolean existsByLabelAndIdNot(String label, Long spotId);
}
