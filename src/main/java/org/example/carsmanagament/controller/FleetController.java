package org.example.carsmanagament.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.carsmanagament.dtos.FleetOverviewDto;
import org.example.carsmanagament.dtos.ServiceRecordDto;
import org.example.carsmanagament.dtos.VehicleCreateRequest;
import org.example.carsmanagament.dtos.VehicleDto;
import org.example.carsmanagament.service.FleetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/fleet")
@RequiredArgsConstructor
public class FleetController {

    private final FleetService fleetService;

    @GetMapping("/overview/{orgId}")
    public ResponseEntity<FleetOverviewDto> getFleetOverview(@PathVariable UUID orgId) {
        FleetOverviewDto overview = fleetService.getFleetOverview(orgId);
        return ResponseEntity.ok(overview);
    }

    @GetMapping("/vehicles/{orgId}")
    public ResponseEntity<List<VehicleDto>> getAllVehicles(@PathVariable UUID orgId) {
        List<VehicleDto> vehicles = fleetService.getAllVehicles(orgId);
        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("/vehicles/{orgId}/type/{type}")
    public ResponseEntity<List<VehicleDto>> getVehiclesByType(
            @PathVariable UUID orgId,
            @PathVariable String type) {
        List<VehicleDto> vehicles = fleetService.getVehiclesByType(orgId, type);
        return ResponseEntity.ok(vehicles);
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<VehicleDto> getVehicleById(@PathVariable UUID vehicleId) {
        return fleetService.getVehicleById(vehicleId)
            .map(vehicle -> ResponseEntity.ok(vehicle))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/vehicles")
    public ResponseEntity<VehicleDto> createVehicle(@Valid @RequestBody VehicleCreateRequest request) {
        try {
            VehicleDto createdVehicle = fleetService.createVehicle(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdVehicle);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/vehicle/{vehicleId}")
    public ResponseEntity<VehicleDto> updateVehicle(
            @PathVariable UUID vehicleId,
            @Valid @RequestBody VehicleCreateRequest request) {
        try {
            VehicleDto updatedVehicle = fleetService.updateVehicle(vehicleId, request);
            return ResponseEntity.ok(updatedVehicle);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/vehicle/{vehicleId}")
    public ResponseEntity<Void> deleteVehicle(@PathVariable UUID vehicleId) {
        try {
            fleetService.deleteVehicle(vehicleId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/vehicle/{vehicleId}/service-history")
    public ResponseEntity<List<ServiceRecordDto>> getVehicleServiceHistory(@PathVariable UUID vehicleId) {
        List<ServiceRecordDto> serviceHistory = fleetService.getVehicleServiceHistory(vehicleId);
        return ResponseEntity.ok(serviceHistory);
    }
}