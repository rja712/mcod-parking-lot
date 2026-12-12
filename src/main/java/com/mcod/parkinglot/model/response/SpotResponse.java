package com.mcod.parkinglot.model.response;

import com.mcod.parkinglot.model.enums.SpotDimension;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpotResponse {

    private Long id;
    private String label;
    private SpotDimension dimension;
    private String description;
    private Long floorId;
    private boolean active;
}
