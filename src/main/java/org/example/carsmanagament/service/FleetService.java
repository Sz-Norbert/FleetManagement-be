package org.example.carsmanagament.service;

import lombok.RequiredArgsConstructor;
import org.example.carsmanagament.dtos.FleetOverviewDto;
import org.example.carsmanagament.dtos.ServiceRecordDto;
import org.example.carsmanagament.dtos.VehicleCreateRequest;
import org.example.carsmanagament.dtos.VehicleDto;
import org.example.carsmanagament.entity.Vehicle;
import org.example.carsmanagament.mapper.ServiceRecordMapper;
import org.example.carsmanagament.mapper.VehicleMapper;
import org.example.carsmanagament.repository.ServiceRecordRepository;
import org.example.carsmanagament.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class FleetService {

    private final VehicleRepository vehicleRepository;
    private final ServiceRecordRepository serviceRecordRepository;
    private final VehicleMapper vehicleMapper;
    private final
    ServiceRecordMapper serviceRecordMapper;

    public FleetOverviewDto getFleetOverview(UUID orgId) {
        FleetOverviewDto overview = new FleetOverviewDto();
        
        // Basic counts
        long totalVehicles = vehicleRepository.countByOrgId(orgId);
        long assignedVehicles = vehicleRepository.countAssignedVehiclesByOrgId(orgId);
        
        overview.setTotalVehicles((int) totalVehicles);
        overview.setAssignedVehicles((int) assignedVehicles);
        overview.setAvailableVehicles((int) (totalVehicles - assignedVehicles));
        
        // Total maintenance cost
        BigDecimal totalCost = serviceRecordRepository.sumCostByOrgId(orgId);
        overview.setTotalMaintenanceCost(totalCost);
        
        // Vehicles by type
        List<Object[]> typeResults = vehicleRepository.countVehiclesByTypeAndOrgId(orgId);
        Map<String, Integer> vehiclesByType = new HashMap<>();
        for (Object[] result : typeResults) {
            vehiclesByType.put((String) result[0], ((Number) result[1]).intValue());
        }
        overview.setVehiclesByType(vehiclesByType);
        
        // Recently added vehicles
        List<Vehicle> recentVehicles = vehicleRepository.findTop5ByOrgIdOrderByCreatedAtDesc(orgId);
        overview.setRecentlyAddedVehicles(vehicleMapper.toDtoList(recentVehicles));
        
        // Recent maintenance (using PageRequest to limit results)
        List<org.example.carsmanagament.entity.ServiceRecord> recentMaintenance = 
            serviceRecordRepository.findTop10ByOrgIdOrderByDateDesc(orgId);
        overview.setUpcomingMaintenance(serviceRecordMapper.toDtoList(recentMaintenance));
        
        return overview;
    }

    @Transactional(readOnly = true)
    public List<VehicleDto> getAllVehicles(UUID orgId) {
        List<Vehicle> vehicles = vehicleRepository.findByOrgIdOrderByCreatedAtDesc(orgId);
        return vehicleMapper.toDtoList(vehicles);
    }

    @Transactional(readOnly = true)
    public Optional<VehicleDto> getVehicleById(UUID vehicleId) {
        return vehicleRepository.findById(vehicleId)
            .map(vehicleMapper::toDto);
    }

    public VehicleDto createVehicle(VehicleCreateRequest request) {
        // Check for duplicate VIN
        if (vehicleRepository.findByVin(request.getVin()).isPresent()) {
            throw new IllegalArgumentException("Vehicle with VIN " + request.getVin() + " already exists");
        }
        
        // Check for duplicate registration number
        if (vehicleRepository.findByRegNumber(request.getRegNumber()).isPresent()) {
            throw new IllegalArgumentException("Vehicle with registration number " + request.getRegNumber() + " already exists");
        }
        
        Vehicle vehicle = vehicleMapper.toEntity(request);
        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return vehicleMapper.toDto(savedVehicle);
    }

    public VehicleDto updateVehicle(UUID vehicleId, VehicleCreateRequest request) {
        Vehicle existingVehicle = vehicleRepository.findById(vehicleId)
            .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with id: " + vehicleId));
        
        // Check for duplicate VIN (excluding current vehicle)
        vehicleRepository.findByVin(request.getVin())
            .filter(v -> !v.getId().equals(vehicleId))
            .ifPresent(v -> {
                throw new IllegalArgumentException("Vehicle with VIN " + request.getVin() + " already exists");
            });
        
        // Check for duplicate registration number (excluding current vehicle)
        vehicleRepository.findByRegNumber(request.getRegNumber())
            .filter(v -> !v.getId().equals(vehicleId))
            .ifPresent(v -> {
                throw new IllegalArgumentException("Vehicle with registration number " + request.getRegNumber() + " already exists");
            });
        
        // Update fields
        existingVehicle.setVin(request.getVin());
        existingVehicle.setRegNumber(request.getRegNumber());
        existingVehicle.setType(request.getType());
        existingVehicle.setMake(request.getMake());
        existingVehicle.setModel(request.getModel());
        existingVehicle.setYear(request.getYear());
        existingVehicle.setFuelType(request.getFuelType());
        existingVehicle.setOdometer(request.getOdometer());
        existingVehicle.setTags(request.getTags());
        
        Vehicle savedVehicle = vehicleRepository.save(existingVehicle);
        return vehicleMapper.toDto(savedVehicle);
    }

    public void deleteVehicle(UUID vehicleId) {
        if (!vehicleRepository.existsById(vehicleId)) {
            throw new IllegalArgumentException("Vehicle not found with id: " + vehicleId);
        }
        vehicleRepository.deleteById(vehicleId);
    }

    @Transactional(readOnly = true)
    public List<VehicleDto> getVehiclesByType(UUID orgId, String type) {
        List<Vehicle> vehicles = vehicleRepository.findByOrgIdAndType(orgId, type);
        return vehicleMapper.toDtoList(vehicles);
    }

    @Transactional(readOnly = true)
    public List<ServiceRecordDto> getVehicleServiceHistory(UUID vehicleId) {
        List<org.example.carsmanagament.entity.ServiceRecord> serviceRecords = 
            serviceRecordRepository.findByVehicleIdOrderByDateDesc(vehicleId);
        return serviceRecordMapper.toDtoList(serviceRecords);
    }
}