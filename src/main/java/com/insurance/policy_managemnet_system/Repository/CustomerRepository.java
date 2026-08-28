package com.insurance.policy_managemnet_system.Repository;

import com.insurance.policy_managemnet_system.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
