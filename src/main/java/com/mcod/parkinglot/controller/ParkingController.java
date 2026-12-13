package com.mcod.parkinglot.controller;

import com.mcod.parkinglot.model.request.ParkRequest;
import com.mcod.parkinglot.model.response.ParkResponse;
import com.mcod.parkinglot.model.response.UnparkResponse;
import com.mcod.parkinglot.service.ParkingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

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

    @PostMapping("/{ticketId}/unpark")
    public UnparkResponse unpark(@PathVariable UUID ticketId) {
        return parkingService.unpark(ticketId);
    }
}
