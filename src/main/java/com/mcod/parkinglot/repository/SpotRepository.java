package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.model.enums.SpotDimension;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpotRepository extends JpaRepository<Spot, Long> {

    @Query("""
            select s from Spot s
            where s.active = true
              and s.dimension = :dimension
              and not exists (select 1 from ActiveParking a where a.spot = s)
            order by s.floor.id, s.id
            """)
    List<Spot> findFreeSpots(@Param("dimension") SpotDimension dimension, Pageable pageable);

    @Query("select s.active from Spot s where s.id = :id")
    Optional<Boolean> findActiveById(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Spot s where s.id = :id")
    Optional<Spot> findByIdForUpdate(@Param("id") Long id);
}
