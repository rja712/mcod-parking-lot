package com.mcod.parkinglot.entity;

import com.mcod.parkinglot.model.enums.PricingType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pricing_strategy_config")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PricingStrategyConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private PricingType strategyType;

    private String params;

    private Boolean active;
}
