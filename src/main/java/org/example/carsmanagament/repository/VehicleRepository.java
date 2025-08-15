package org.example.carsmanagament.repository;

import org.example.carsmanagament.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {
    
    List<Vehicle> findByOrgIdOrderByCreatedAtDesc(UUID orgId);
    
    Optional<Vehicle> findByVin(String vin);
    
    Optional<Vehicle> findByRegNumber(String regNumber);
    
    List<Vehicle> findByOrgIdAndType(UUID orgId, String type);
    
    @Query("SELECT COUNT(v) FROM Vehicle v WHERE v.orgId = :orgId")
    long countByOrgId(@Param("orgId") UUID orgId);
    
    @Query("SELECT COUNT(v) FROM Vehicle v JOIN v.users u WHERE v.orgId = :orgId")
    long countAssignedVehiclesByOrgId(@Param("orgId") UUID orgId);
    
    @Query("SELECT v.type, COUNT(v) FROM Vehicle v WHERE v.orgId = :orgId GROUP BY v.type")
    List<Object[]> countVehiclesByTypeAndOrgId(@Param("orgId") UUID orgId);
    
    List<Vehicle> findTop5ByOrgIdOrderByCreatedAtDesc(UUID orgId);
}