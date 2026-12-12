package com.mcod.parkinglot.controller;

import com.mcod.parkinglot.model.request.ParkRequest;
import com.mcod.parkinglot.model.response.ParkResponse;
import com.mcod.parkinglot.model.response.UnparkResponse;
import com.mcod.parkinglot.service.ParkingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/parking")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService parkingService;

    @PostMapping("/park")
    @ResponseStatus(HttpStatus.CREATED)
    public ParkResponse park(@Valid @RequestBody ParkRequest request) {
        return parkingService.park(request);
    }

    @PostMapping("/{parkingId}/unpark")
    public UnparkResponse unpark(@PathVariable Long parkingId) {
        return parkingService.unpark(parkingId);
    }
}
