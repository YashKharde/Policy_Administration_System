package com.insurance.policy_managemnet_system.Repository;

import com.insurance.policy_managemnet_system.Entity.PolicyType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyTypeRepository extends JpaRepository<PolicyType,Long> {
}
