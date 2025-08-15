package org.example.carsmanagament.repository;

import org.example.carsmanagament.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    
    List<User> findByOrgIdOrderByFullNameAsc(UUID orgId);
    
    Optional<User> findByEmail(String email);
    
    List<User> findByOrgIdAndStatus(UUID orgId, String status);
}