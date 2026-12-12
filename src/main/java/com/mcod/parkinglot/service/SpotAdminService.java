package com.mcod.parkinglot.service;

import com.mcod.parkinglot.model.request.SpotRequest;
import com.mcod.parkinglot.model.response.SpotResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class SpotAdminService {

    public SpotResponse create(SpotRequest request) {
        throw new UnsupportedOperationException();
    }

    public List<SpotResponse> list(Long floorId, Boolean active) {
        throw new UnsupportedOperationException();
    }

    public SpotResponse get(Long id) {
        throw new UnsupportedOperationException();
    }

    public SpotResponse update(Long id, SpotRequest request) {
        throw new UnsupportedOperationException();
    }

    public void delete(Long id) {
        throw new UnsupportedOperationException();
    }
}
