package org.example.carsmanagament.dtos;

import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Data
public class DocumentDto {

    private Long vehicleId;
    private String type;
    private String numberPlate;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String status;
    private Map<String, Object> meta;



}
