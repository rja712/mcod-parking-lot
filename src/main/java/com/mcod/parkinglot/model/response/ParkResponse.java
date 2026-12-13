package com.mcod.parkinglot.model.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParkResponse {

    private UUID ticketId;
    private Long vehicleId;
    private Long spotId;
    private String spotLabel;
    private Long floorId;
    private LocalDateTime startTime;
}
