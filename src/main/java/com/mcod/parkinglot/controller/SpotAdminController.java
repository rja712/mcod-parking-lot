package com.mcod.parkinglot.controller;

import com.mcod.parkinglot.model.request.SpotRequest;
import com.mcod.parkinglot.model.response.SpotResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/spots")
public class SpotAdminController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SpotResponse create(@Valid @RequestBody SpotRequest request) {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED);
    }

    @GetMapping
    public List<SpotResponse> list(
            @RequestParam(required = false) Long floorId,
            @RequestParam(required = false) Boolean active) {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED);
    }

    @GetMapping("/{id}")
    public SpotResponse get(@PathVariable Long id) {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED);
    }

    @PutMapping("/{id}")
    public SpotResponse update(@PathVariable Long id, @Valid @RequestBody SpotRequest request) {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        throw new ResponseStatusException(HttpStatus.NOT_IMPLEMENTED);
    }
}
