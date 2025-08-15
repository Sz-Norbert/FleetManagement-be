package org.example.carsmanagament.dtos;

import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
public class VehicleCreateRequest {

    @NotBlank
    private String vin;
    
    @NotBlank
    private String regNumber;
    
    @NotBlank
    private String type;
    
    @NotBlank
    private String make;
    
    @NotBlank
    private String model;
    
    private Integer year;
    private String fuelType;
    private Long odometer;
    private Map<String, Object> tags;
}