package org.example.carsmanagament.dtos;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Data
public class VehicleDetailResponseDto {


    private String vin;
    private String regNumber;
    private String type;
    private String make;
    private String model;
    private Integer year;
    private String fuelType;
    private Long odometer;
    private Map<String, Object> tags;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private List<UserDto> assignedUsers;
}
