package com.mcod.parkinglot.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkResponse {

    private Long parkingId;
    private Long vehicleId;
    private Long spotId;
    private String spotLabel;
    private Long floorId;
    private LocalDateTime startTime;
}
