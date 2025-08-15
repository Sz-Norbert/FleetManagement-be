package org.example.carsmanagament.repository;

import org.example.carsmanagament.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface DocumentRepository extends JpaRepository<Document, UUID> {
    
    List<Document> findByOrgIdOrderByCreatedAtDesc(UUID orgId);
    
    List<Document> findByVehicleIdOrderByCreatedAtDesc(UUID vehicleId);
    
    List<Document> findByOrgIdAndTypeOrderByCreatedAtDesc(UUID orgId, String type);
    
    List<Document> findByOrgIdAndStatusOrderByCreatedAtDesc(UUID orgId, String status);
    
    @Query("SELECT d FROM Document d WHERE d.orgId = :orgId AND d.expiryDate BETWEEN :startDate AND :endDate ORDER BY d.expiryDate ASC")
    List<Document> findExpiringDocuments(@Param("orgId") UUID orgId, @Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT COUNT(d) FROM Document d WHERE d.orgId = :orgId")
    long countByOrgId(@Param("orgId") UUID orgId);
    
    @Query("SELECT COUNT(d) FROM Document d WHERE d.orgId = :orgId AND d.status = :status")
    long countByOrgIdAndStatus(@Param("orgId") UUID orgId, @Param("status") String status);
    
    @Query("SELECT d.type, COUNT(d) FROM Document d WHERE d.orgId = :orgId GROUP BY d.type")
    List<Object[]> countDocumentsByTypeAndOrgId(@Param("orgId") UUID orgId);
}