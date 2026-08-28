package com.insurance.policy_managemnet_system.Repository;

import com.insurance.policy_managemnet_system.Entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim,Long> {
}