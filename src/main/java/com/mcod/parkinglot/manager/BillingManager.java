package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.Billing;
import com.mcod.parkinglot.exception.ResourceNotFoundException;
import com.mcod.parkinglot.model.enums.BillingStatus;
import com.mcod.parkinglot.repository.BillingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class BillingManager {

    private final BillingRepository billingRepository;

    public Billing create(Long parkingRecordId, BigDecimal amount) {
        return billingRepository.save(Billing.builder()
                .parkingRecordId(parkingRecordId)
                .amount(amount)
                .status(BillingStatus.PENDING)
                .build());
    }

    public Billing get(Long parkingRecordId) {
        return billingRepository.findById(parkingRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found for parking record: " + parkingRecordId));
    }
}
