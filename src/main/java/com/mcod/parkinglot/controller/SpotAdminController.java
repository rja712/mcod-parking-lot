package com.mcod.parkinglot.controller;

import com.mcod.parkinglot.model.request.SpotRequest;
import com.mcod.parkinglot.model.response.SpotResponse;
import com.mcod.parkinglot.service.SpotAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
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
    public List<SpotResponse> list(
            @RequestParam(required = false) Long floorId,
            @RequestParam(required = false) Boolean active) {
        return spotAdminService.list(floorId, active);
    }

    @GetMapping("/{id}")
    public SpotResponse get(@PathVariable Long id) {
        return spotAdminService.get(id);
    }

    @PutMapping("/{id}")
    public SpotResponse update(@PathVariable Long id, @Valid @RequestBody SpotRequest request) {
        return spotAdminService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        spotAdminService.delete(id);
    }
}
