package com.mcod.parkinglot.controller;

import com.mcod.parkinglot.model.request.ParkRequest;
import com.mcod.parkinglot.model.response.ParkResponse;
import com.mcod.parkinglot.model.response.UnparkResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/parkings")
public class ParkingController {

    @PostMapping("/park")
    @ResponseStatus(HttpStatus.CREATED)
    public ParkResponse park(@Valid @RequestBody ParkRequest request) {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED);
    }

    @PostMapping("/{parkingId}/unpark")
    public UnparkResponse unpark(@PathVariable Long parkingId) {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED);
    }
}
