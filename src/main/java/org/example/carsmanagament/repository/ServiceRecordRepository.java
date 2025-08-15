package org.example.carsmanagament.repository;

import org.example.carsmanagament.entity.ServiceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, UUID> {
    
    List<ServiceRecord> findByVehicleIdOrderByDateDesc(UUID vehicleId);
    
    @Query("SELECT COALESCE(SUM(sr.cost), 0) FROM ServiceRecord sr JOIN sr.vehicle v WHERE v.orgId = :orgId")
    BigDecimal sumCostByOrgId(@Param("orgId") UUID orgId);
    
    @Query("SELECT sr FROM ServiceRecord sr JOIN sr.vehicle v WHERE v.orgId = :orgId ORDER BY sr.date DESC")
    List<ServiceRecord> findTop10ByOrgIdOrderByDateDesc(@Param("orgId") UUID orgId);
}