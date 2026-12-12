package com.mcod.parkinglot.model.request;

import com.mcod.parkinglot.model.enums.VehicleType;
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
public class ParkRequest {

    @NotBlank
    @Size(max = 20)
    private String registrationNumber;

    @NotNull
    private VehicleType vehicleType;
}
