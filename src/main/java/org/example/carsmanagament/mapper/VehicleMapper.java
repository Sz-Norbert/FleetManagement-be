package org.example.carsmanagament.mapper;

import org.example.carsmanagament.dtos.VehicleCreateRequest;
import org.example.carsmanagament.dtos.VehicleDto;
import org.example.carsmanagament.entity.Vehicle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface VehicleMapper {

    VehicleMapper INSTANCE = Mappers.getMapper(VehicleMapper.class);

    VehicleDto toDto(Vehicle vehicle);

    Vehicle toEntity(VehicleCreateRequest vehicleCreateRequest);

    List<VehicleDto> toDtoList(List<Vehicle> vehicles);
}
