package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.model.enums.SpotDimension;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SpotRepository extends JpaRepository<Spot, Long> {

    @Query("""
            select s from Spot s
            where s.active = true
              and s.dimension = :dimension
              and not exists (select 1 from ActiveParking a where a.spot = s)
            order by s.floor.id, s.id
            limit 1
            """)
    Optional<Spot> findFreeSpotsByDimension(@Param("dimension") SpotDimension dimension);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Spot s where s.id = :spotId")
    Optional<Spot> findByIdForUpdate(@Param("spotId") Long spotId);

    boolean existsByLabel(String label);

    boolean existsByLabelAndIdNot(String label, Long spotId);
}
