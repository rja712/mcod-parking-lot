package com.mcod.parkinglot.model.request;

import com.mcod.parkinglot.model.enums.SpotDimension;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpotRequest {

    @NotBlank
    @Size(max = 50)
    private String label;

    @NotNull
    private SpotDimension dimension;

    @Size(max = 255)
    private String description;

    @NotNull
    private Long floorId;

    @NotNull
    private Boolean active;
}
