package org.example.carsmanagament.dtos;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class FleetOverviewDto {
    private int totalVehicles;
    private int availableVehicles;
    private int assignedVehicles;
    private BigDecimal totalMaintenanceCost;
    private Map<String, Integer> vehiclesByType;
    private Map<String, Integer> vehiclesByStatus;
    private List<VehicleDto> recentlyAddedVehicles;
    private List<ServiceRecordDto> upcomingMaintenance;
}