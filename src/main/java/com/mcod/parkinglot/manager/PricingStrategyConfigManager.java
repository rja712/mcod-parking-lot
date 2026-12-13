package com.mcod.parkinglot.manager;

import com.mcod.parkinglot.entity.PricingStrategyConfig;
import com.mcod.parkinglot.exception.InvalidStateException;
import com.mcod.parkinglot.repository.PricingStrategyConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PricingStrategyConfigManager {

    private final PricingStrategyConfigRepository pricingStrategyConfigRepository;

    public PricingStrategyConfig getActive() {
        return pricingStrategyConfigRepository.findByActiveTrue()
                .orElseThrow(() -> new InvalidStateException("No active pricing strategy configured"));
    }
}
