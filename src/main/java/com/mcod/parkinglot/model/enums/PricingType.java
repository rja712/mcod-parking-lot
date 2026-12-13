package com.mcod.parkinglot.model.enums;

import com.mcod.parkinglot.strategy.pricing.params.FlatFeeParams;
import com.mcod.parkinglot.strategy.pricing.params.PricingParams;
import com.mcod.parkinglot.strategy.pricing.params.TimeBasedParams;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum PricingType {

    FLAT_FEE(FlatFeeParams.class),
    TIME_BASED(TimeBasedParams.class);

    private final Class<? extends PricingParams> paramsType;
}
