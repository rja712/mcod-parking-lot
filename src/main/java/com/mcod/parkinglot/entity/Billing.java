package com.mcod.parkinglot.entity;

import com.mcod.parkinglot.model.enums.BillingStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "billing")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Billing {

    @Id
    @Column(name = "parking_record_id")
    private Long parkingRecordId;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private BillingStatus status;
}
