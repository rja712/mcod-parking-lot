package com.mcod.parkinglot.mapper;

import com.mcod.parkinglot.entity.Spot;
import com.mcod.parkinglot.model.response.SpotResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper
public interface SpotMapper {

    @Mapping(target = "floorId", source = "floor.id")
    SpotResponse toSpotResponse(Spot spot);

    List<SpotResponse> toSpotResponses(List<Spot> spots);
}
