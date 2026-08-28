package com.insurance.policy_managemnet_system.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Data
public class PolicyType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "POLICY_TYPE_ID")
    Long id;
    String name;
    BigDecimal basePremium;
    @OneToMany(mappedBy = "policyType")
    List<Policy> policies;
}
