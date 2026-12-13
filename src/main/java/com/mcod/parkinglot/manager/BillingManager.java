package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.Billing;
import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.model.enums.BillingStatus;
import com.mcod.parkinglot.repository.BillingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class BillingManager {

    private final BillingRepository billingRepository;

    public Billing create(ParkingRecord record, BigDecimal amount) {
        return billingRepository.save(Billing.builder()
                .parkingRecordId(record.getId())
                .amount(amount)
                .status(BillingStatus.PENDING)
                .build());
    }
}
