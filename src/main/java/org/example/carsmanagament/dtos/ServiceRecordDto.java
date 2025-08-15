package org.example.carsmanagament.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
public class ServiceRecordDto {
    private LocalDate date;
    private Long odometer;
    private String workshop;
    private BigDecimal cost;
    private Map<String, Object> items;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}