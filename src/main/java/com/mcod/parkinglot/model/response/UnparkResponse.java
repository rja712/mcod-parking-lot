package com.mcod.parkinglot.model.response;

import com.mcod.parkinglot.model.enums.BillingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnparkResponse {

    private UUID ticketId;
    private Long vehicleId;
    private Long spotId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal amount;
    private BillingStatus billingStatus;
}
