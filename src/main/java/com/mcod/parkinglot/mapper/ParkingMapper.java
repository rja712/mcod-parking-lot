package com.mcod.parkinglot.mapper;

import com.mcod.parkinglot.entity.ActiveParking;
import com.mcod.parkinglot.entity.Billing;
import com.mcod.parkinglot.entity.ParkingRecord;
import com.mcod.parkinglot.model.response.ParkResponse;
import com.mcod.parkinglot.model.response.UnparkResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface ParkingMapper {

    @Mapping(target = "parkingId", source = "id")
    @Mapping(target = "vehicleId", source = "vehicle.id")
    @Mapping(target = "spotId", source = "spot.id")
    @Mapping(target = "spotLabel", source = "spot.label")
    @Mapping(target = "floorId", source = "spot.floor.id")
    ParkResponse toParkResponse(ActiveParking activeParking);

    @Mapping(target = "parkingId", source = "record.id")
    @Mapping(target = "vehicleId", source = "record.vehicle.id")
    @Mapping(target = "spotId", source = "record.spot.id")
    @Mapping(target = "startTime", source = "record.startTime")
    @Mapping(target = "endTime", source = "record.endTime")
    @Mapping(target = "amount", source = "billing.amount")
    @Mapping(target = "billingStatus", source = "billing.status")
    UnparkResponse toUnparkResponse(ParkingRecord record, Billing billing);
}
