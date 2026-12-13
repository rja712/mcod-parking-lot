package com.mcod.parkinglot.controller;

import com.mcod.parkinglot.model.request.SpotRequest;
import com.mcod.parkinglot.model.response.SpotResponse;
import com.mcod.parkinglot.service.SpotAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/spot")
@RequiredArgsConstructor
public class SpotAdminController {

    private final SpotAdminService spotAdminService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SpotResponse create(@Valid @RequestBody SpotRequest request) {
        return spotAdminService.create(request);
    }

    @GetMapping
    public List<SpotResponse> list(@RequestParam Boolean active) {
        return spotAdminService.list(active);
    }

    @GetMapping("/{spotId}")
    public SpotResponse get(@PathVariable Long spotId) {
        return spotAdminService.get(spotId);
    }

    @PutMapping("/{spotId}")
    public SpotResponse update(@PathVariable Long spotId, @Valid @RequestBody SpotRequest request) {
        return spotAdminService.update(spotId, request);
    }

    @DeleteMapping("/{spotId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long spotId) {
        spotAdminService.delete(spotId);
    }
}
